package com.harmonia.example.widget;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/widgets")
public class WidgetController {
	
	private final WidgetService widgetService;
	
	public WidgetController(WidgetService widgetService) {
		this.widgetService = widgetService;
	}
	
	@PostMapping
	public ResponseEntity<Widget> createWidget(@RequestBody Widget widget) {
		Widget createdWidget = widgetService.createWidget(widget);
		URI location = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(createdWidget.getId())
				.toUri();
		return ResponseEntity.created(location).body(createdWidget);
	}
	
	@GetMapping
	public ResponseEntity<List<Widget>> getWidgets() {
		return ResponseEntity.ok(widgetService.getWidgets());
	}
	
}