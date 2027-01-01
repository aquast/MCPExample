/**
 * 
 */
package de.qterra.mcp.serviceImpl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;


@Service
public class LobidSearch {

	final static Logger logger = LogManager.getLogger(LobidSearch.class);
	private final RestClient restClient;

	public LobidSearch() {
		this.restClient = RestClient.builder()
			.baseUrl("https://lobid.org")
			.defaultHeader("Accept", "application/json")
			.defaultHeader("User-Agent", "LobidApiClient/1.0 (info@hbz-nrw.de)")
			.build();
	}

  @McpTool(description = "Query lobid.org for title")
  public String getTitleResults(@McpToolParam(description = "Title or title keyword") String title) {
	  String titleQuery = URLEncoder.encode(title, StandardCharsets.UTF_8);
	  String result = this.restClient.get().uri("/resources/search?q=title%3" + titleQuery).retrieve().toString();	  
	  return result;
  }
  
  @McpTool(description = "List available query fields")
  public String listFields() {
	  String titleQuery = URLEncoder.encode(title, StandardCharsets.UTF_8);
	  String result = this.restClient.get().uri("/resources/search?q=title%3" + titleQuery).retrieve().toString();	  
	  return result;
  }

}