package com.harmonia.example.widget;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class WidgetService {

	private final WidgetRepository widgetRepository;
	
	public WidgetService(WidgetRepository widgetRepository) {
		this.widgetRepository = widgetRepository;
	}
	
	public Widget createWidget(Widget widget) {
		return widgetRepository.save(widget);
	}
	
	public List<Widget> getWidgets() {
		return widgetRepository.findAll();
	}
	
}
