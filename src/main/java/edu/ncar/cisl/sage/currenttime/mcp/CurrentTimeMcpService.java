package edu.ncar.cisl.sage.currenttime.mcp;

import org.springaicommunity.mcp.annotation.McpTool;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CurrentTimeMcpService {

    @McpTool(description = "Get the time from the server.")
    public LocalDateTime getCurrentTime() {

        return LocalDateTime.now();
    }
}
