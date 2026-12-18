package com.piecekeeper.Gateway;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

@AnalyzeClasses(packages = "com.piecekeeper.Gateway")
public class ArchitectureTest {
    //Tests for naming classes

    @ArchTest
    static final ArchRule controllersShouldBeNamedController =
            classes()
                    .that()
                    .resideInAPackage("..controller..")
                    .should()
                    .haveSimpleNameEndingWith("Controller")
                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule servicesShouldBeNamedService =
            classes()
                    .that()
                    .resideInAPackage("..service..")
                    .should()
                    .haveSimpleNameEndingWith("Service")
                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule gatewayShouldNotHaveRepositories =
            noClasses()
                    .should()
                    .resideInAPackage("..repository..");

}
