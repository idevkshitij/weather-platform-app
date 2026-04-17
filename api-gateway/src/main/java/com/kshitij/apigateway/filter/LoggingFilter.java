package com.kshitij.apigateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.route.Route;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import static org.springframework.cloud.gateway.support.ServerWebExchangeUtils.GATEWAY_ROUTE_ATTR;

import reactor.core.publisher.Mono;

@Component
public class LoggingFilter implements GlobalFilter, Ordered{

	private static final Logger log = LoggerFactory.getLogger(LoggingFilter.class);

	@Override
	public int getOrder() {
		// TODO Auto-generated method stub
		return -1;
	}

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

		//Request Details
		String method = exchange.getRequest().getMethod().name();
		String requestPath = exchange.getRequest().getURI().toString();
		
		//Extract route info (dynamic service info)
		Route route = exchange.getAttribute(GATEWAY_ROUTE_ATTR);
		String routeId = (route != null) ? route.getId() : "unknown route";
		String targetUri = (route != null) ? route.getUri().toString() : "unknown uri";
		
		long startTime = System.currentTimeMillis();
		
		//Pre-Processing Logging
		log.info("Request : {} {} | Route: {} | Target: {}", method, requestPath, routeId, targetUri);
		
		//continue filter chaining the req.
		return chain.filter(exchange)
				.then(Mono.fromRunnable(() -> {
					long timeTaken = System.currentTimeMillis() - startTime;
					
					Integer statusCode = (exchange.getResponse().getStatusCode() != null)
							? exchange.getResponse().getStatusCode().value()
							: 0;
					
					//Post processing logging
					log.info("Response: {} | Time: {} ms | Route: {}", statusCode, timeTaken, routeId);
				}));
		
	}
	
	
	 

}
