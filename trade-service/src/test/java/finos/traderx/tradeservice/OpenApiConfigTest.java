package finos.traderx.tradeservice;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OpenApiConfigTest {

    private OpenApiConfig config;

    @BeforeEach
    void setUp() {
        config = new OpenApiConfig();
    }

    @Test
    void config_shouldReturnOpenAPI_whenCalled() {
        ReflectionTestUtils.setField(config, "port", 18092);

        OpenAPI api = config.config();

        assertNotNull(api);
    }

    @Test
    void config_shouldSetInfo_whenCalled() {
        ReflectionTestUtils.setField(config, "port", 18092);

        OpenAPI api = config.config();

        assertNotNull(api.getInfo());
    }

    @Test
    void config_shouldSetTitle_whenCalled() {
        ReflectionTestUtils.setField(config, "port", 18092);

        OpenAPI api = config.config();
        Info info = api.getInfo();

        assertEquals("FINOS TraderX Trading Service", info.getTitle());
    }

    @Test
    void config_shouldSetVersion_whenCalled() {
        ReflectionTestUtils.setField(config, "port", 18092);

        OpenAPI api = config.config();
        Info info = api.getInfo();

        assertEquals("0.1.0", info.getVersion());
    }

    @Test
    void config_shouldSetDescription_whenCalled() {
        ReflectionTestUtils.setField(config, "port", 18092);

        OpenAPI api = config.config();
        Info info = api.getInfo();

        assertEquals("Service for capturing trades from the UI, validating, and sending for processing", info.getDescription());
    }

    @Test
    void config_shouldAddTwoServers_whenCalled() {
        ReflectionTestUtils.setField(config, "port", 18092);

        OpenAPI api = config.config();
        List<Server> servers = api.getServers();

        assertEquals(2, servers.size());
    }

    @Test
    void config_shouldAddEmptyUrlServer_whenCalled() {
        ReflectionTestUtils.setField(config, "port", 18092);

        OpenAPI api = config.config();
        Server emptyServer = api.getServers().get(0);

        assertEquals("", emptyServer.getUrl());
        assertEquals("Empty URL to help proxied documentation work", emptyServer.getDescription());
    }

    @Test
    void config_shouldAddLocalhostServer_whenCalled() {
        ReflectionTestUtils.setField(config, "port", 18092);

        OpenAPI api = config.config();
        Server localhostServer = api.getServers().get(1);

        assertEquals("http://localhost:18092", localhostServer.getUrl());
        assertEquals("Local Dev URL", localhostServer.getDescription());
    }

    @Test
    void config_shouldUseDefaultPort_whenNotSet() {
        OpenAPI api = config.config();
        Server localhostServer = api.getServers().get(1);

        assertEquals("http://localhost:18092", localhostServer.getUrl());
    }

    @Test
    void config_shouldUseCustomPort_whenSet() {
        ReflectionTestUtils.setField(config, "port", 9999);

        OpenAPI api = config.config();
        Server localhostServer = api.getServers().get(1);

        assertEquals("http://localhost:9999", localhostServer.getUrl());
    }

    @Test
    void config_shouldUsePort8080_whenSet() {
        ReflectionTestUtils.setField(config, "port", 8080);

        OpenAPI api = config.config();
        Server localhostServer = api.getServers().get(1);

        assertEquals("http://localhost:8080", localhostServer.getUrl());
    }

    @Test
    void config_shouldUsePort0_whenSet() {
        ReflectionTestUtils.setField(config, "port", 0);

        OpenAPI api = config.config();
        Server localhostServer = api.getServers().get(1);

        assertEquals("http://localhost:0", localhostServer.getUrl());
    }

    @Test
    void config_shouldUseNegativePort_whenSet() {
        ReflectionTestUtils.setField(config, "port", -1);

        OpenAPI api = config.config();
        Server localhostServer = api.getServers().get(1);

        assertEquals("http://localhost:-1", localhostServer.getUrl());
    }

    @Test
    void config_shouldReturnNewInstance_whenCalledMultipleTimes() {
        ReflectionTestUtils.setField(config, "port", 18092);

        OpenAPI api1 = config.config();
        OpenAPI api2 = config.config();

        assertNotSame(api1, api2);
    }

    @Test
    void config_shouldHaveConsistentInfo_whenCalledMultipleTimes() {
        ReflectionTestUtils.setField(config, "port", 18092);

        OpenAPI api1 = config.config();
        OpenAPI api2 = config.config();

        assertEquals(api1.getInfo().getTitle(), api2.getInfo().getTitle());
        assertEquals(api1.getInfo().getVersion(), api2.getInfo().getVersion());
        assertEquals(api1.getInfo().getDescription(), api2.getInfo().getDescription());
    }

    @Test
    void config_shouldBeInstantiable() {
        OpenApiConfig newConfig = new OpenApiConfig();

        assertNotNull(newConfig);
    }

    @Test
    void config_shouldSetInfoTitle_withCorrectValue() {
        ReflectionTestUtils.setField(config, "port", 18092);

        OpenAPI api = config.config();

        assertTrue(api.getInfo().getTitle().contains("FINOS"));
        assertTrue(api.getInfo().getTitle().contains("TraderX"));
        assertTrue(api.getInfo().getTitle().contains("Trading Service"));
    }

    @Test
    void config_shouldSetInfoDescription_withCorrectValue() {
        ReflectionTestUtils.setField(config, "port", 18092);

        OpenAPI api = config.config();

        assertTrue(api.getInfo().getDescription().contains("capturing trades"));
        assertTrue(api.getInfo().getDescription().contains("validating"));
        assertTrue(api.getInfo().getDescription().contains("processing"));
    }

    @Test
    void config_shouldAddServersInCorrectOrder() {
        ReflectionTestUtils.setField(config, "port", 18092);

        OpenAPI api = config.config();
        List<Server> servers = api.getServers();

        assertEquals("", servers.get(0).getUrl());
        assertTrue(servers.get(1).getUrl().contains("localhost"));
    }

    @Test
    void config_shouldSetEmptyServerDescription() {
        ReflectionTestUtils.setField(config, "port", 18092);

        OpenAPI api = config.config();
        Server emptyServer = api.getServers().get(0);

        assertTrue(emptyServer.getDescription().contains("Empty URL"));
        assertTrue(emptyServer.getDescription().contains("proxied"));
    }

    @Test
    void config_shouldSetLocalhostServerDescription() {
        ReflectionTestUtils.setField(config, "port", 18092);

        OpenAPI api = config.config();
        Server localhostServer = api.getServers().get(1);

        assertTrue(localhostServer.getDescription().contains("Local Dev"));
    }

    @Test
    void config_shouldUseMaxPort_whenSet() {
        ReflectionTestUtils.setField(config, "port", 65535);

        OpenAPI api = config.config();
        Server localhostServer = api.getServers().get(1);

        assertEquals("http://localhost:65535", localhostServer.getUrl());
    }

    @Test
    void config_shouldHaveNonNullServers() {
        ReflectionTestUtils.setField(config, "port", 18092);

        OpenAPI api = config.config();

        assertNotNull(api.getServers());
        assertFalse(api.getServers().isEmpty());
    }

    @Test
    void config_shouldHaveNonNullInfo() {
        ReflectionTestUtils.setField(config, "port", 18092);

        OpenAPI api = config.config();

        assertNotNull(api.getInfo());
        assertNotNull(api.getInfo().getTitle());
        assertNotNull(api.getInfo().getVersion());
        assertNotNull(api.getInfo().getDescription());
    }
}
