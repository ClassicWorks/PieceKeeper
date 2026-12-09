package com.piecekeeper.Gateway;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.tngtech.archunit.junit.AnalyzeClasses;

@AnalyzeClasses(packages = "com.piecekeeper.Gateway")
@SpringBootTest
class GatewayApplicationTest {

	@Test
	void contextLoads() {
	}

	@AnalyzeClasses(packages = "com.piecekeeper.Gateway")
	public static class ArchitectureTest {
	}
}
