package finos.traderx.positionservice;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class OpenApiConfigTest {

    @InjectMocks
    private OpenApiConfig openApiConfig;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(openApiConfig, "port", 18090);
    }

    @Test
    void shouldCreateOpenAPIConfig() {
        OpenAPI openAPI = openApiConfig.config();

        assertNotNull(openAPI);
    }

    @Test
    void shouldHaveCorrectTitle() {
        OpenAPI openAPI = openApiConfig.config();
        Info info = openAPI.getInfo();

        assertNotNull(info);
        assertEquals("FINOS TraderX Position Service", info.getTitle());
    }

    @Test
    void shouldHaveCorrectVersion() {
        OpenAPI openAPI = openApiConfig.config();
        Info info = openAPI.getInfo();

        assertNotNull(info);
        assertEquals("0.1.0", info.getVersion());
    }

    @Test
    void shouldHaveCorrectDescription() {
        OpenAPI openAPI = openApiConfig.config();
        Info info = openAPI.getInfo();

        assertNotNull(info);
        assertEquals("Service for retrieving blotter data, for trades and positions", info.getDescription());
    }

    @Test
    void shouldHaveTwoServers() {
        OpenAPI openAPI = openApiConfig.config();
        List<Server> servers = openAPI.getServers();

        assertNotNull(servers);
        assertEquals(2, servers.size());
    }

    @Test
    void shouldHaveEmptyUrlServer() {
        OpenAPI openAPI = openApiConfig.config();
        List<Server> servers = openAPI.getServers();

        Server emptyServer = servers.get(0);
        assertNotNull(emptyServer);
        assertEquals("", emptyServer.getUrl());
        assertEquals("Empty URL to help proxied documentation work", emptyServer.getDescription());
    }

    @Test
    void shouldHaveLocalhostServer() {
        OpenAPI openAPI = openApiConfig.config();
        List<Server> servers = openAPI.getServers();

        Server localhostServer = servers.get(1);
        assertNotNull(localhostServer);
        assertEquals("http://localhost:18090", localhostServer.getUrl());
        assertEquals("Local Dev URL", localhostServer.getDescription());
    }

    @Test
    void shouldUseConfiguredPort() {
        ReflectionTestUtils.setField(openApiConfig, "port", 8080);
        OpenAPI openAPI = openApiConfig.config();
        List<Server> servers = openAPI.getServers();

        Server localhostServer = servers.get(1);
        assertEquals("http://localhost:8080", localhostServer.getUrl());
    }

    @Test
    void shouldHandleZeroPort() {
        ReflectionTestUtils.setField(openApiConfig, "port", 0);
        OpenAPI openAPI = openApiConfig.config();
        List<Server> servers = openAPI.getServers();

        Server localhostServer = servers.get(1);
        assertEquals("http://localhost:0", localhostServer.getUrl());
    }

    @Test
    void shouldHandleNegativePort() {
        ReflectionTestUtils.setField(openApiConfig, "port", -1);
        OpenAPI openAPI = openApiConfig.config();
        List<Server> servers = openAPI.getServers();

        Server localhostServer = servers.get(1);
        assertEquals("http://localhost:-1", localhostServer.getUrl());
    }

    @Test
    void shouldHandleMaxPort() {
        ReflectionTestUtils.setField(openApiConfig, "port", 65535);
        OpenAPI openAPI = openApiConfig.config();
        List<Server> servers = openAPI.getServers();

        Server localhostServer = servers.get(1);
        assertEquals("http://localhost:65535", localhostServer.getUrl());
    }

    @Test
    void shouldCreateMultipleConfigs() {
        OpenAPI openAPI1 = openApiConfig.config();
        OpenAPI openAPI2 = openApiConfig.config();

        assertNotNull(openAPI1);
        assertNotNull(openAPI2);
        assertNotSame(openAPI1, openAPI2);
    }

    @Test
    void shouldHaveNonNullInfo() {
        OpenAPI openAPI = openApiConfig.config();

        assertNotNull(openAPI.getInfo());
    }

    @Test
    void shouldHaveNonNullServers() {
        OpenAPI openAPI = openApiConfig.config();

        assertNotNull(openAPI.getServers());
        assertFalse(openAPI.getServers().isEmpty());
    }

    @Test
    void shouldHaveCorrectServerOrder() {
        OpenAPI openAPI = openApiConfig.config();
        List<Server> servers = openAPI.getServers();

        assertEquals("", servers.get(0).getUrl());
        assertTrue(servers.get(1).getUrl().startsWith("http://localhost:"));
    }
}
