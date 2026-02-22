# ──────────────────────────────────────────────────────────────────────
#  SAB_Filmovi – Movie Database Project
#  University of Belgrade, School of Electrical Engineering
#  Course: Software Architecture and Databases (SAB)
# ──────────────────────────────────────────────────────────────────────

# ── Configuration ────────────────────────────────────────────────────
JAVAC       = javac
JAVA        = java
JAR         = jar

SRC_DIR     = src
OUT_DIR     = out
LIB_DIR     = lib

MAIN_CLASS  = rs.ac.bg.etf.sab.StudentMain
TEST_CLASS  = rs.ac.bg.etf.sab.PublicTest

# JDBC driver (place the JAR in ./lib/)
JDBC_JAR    = $(LIB_DIR)/mssql-jdbc-13.2.0.jre11.jar

# JUnit + Hamcrest (place JARs in ./lib/)
JUNIT_JAR   = $(LIB_DIR)/junit-4.13.2.jar
HAMCREST    = $(LIB_DIR)/hamcrest-core-1.3.jar

# Test framework provided by course
SAB_TEST    = $(LIB_DIR)/SAB_projekat_2025_javni_test.jar

# Assemble classpath (Windows-style separator)
SEP         = ;
CP_COMPILE  = $(SRC_DIR)$(SEP)$(JDBC_JAR)$(SEP)$(SAB_TEST)$(SEP)$(JUNIT_JAR)$(SEP)$(HAMCREST)
CP_RUN      = $(OUT_DIR)$(SEP)$(JDBC_JAR)$(SEP)$(SAB_TEST)$(SEP)$(JUNIT_JAR)$(SEP)$(HAMCREST)

# ── Source files ─────────────────────────────────────────────────────
SOURCES     = $(shell dir /S /B $(SRC_DIR)\*.java 2>nul)

# ══════════════════════════════════════════════════════════════════════
#  Targets
# ══════════════════════════════════════════════════════════════════════

.PHONY: all compile run test clean help

## Default target
all: compile

## Compile all Java sources
compile:
	@if not exist "$(OUT_DIR)" mkdir "$(OUT_DIR)"
	$(JAVAC) -encoding UTF-8 -d $(OUT_DIR) -cp "$(CP_COMPILE)" -sourcepath $(SRC_DIR) \
		$(SRC_DIR)/rs/ac/bg/etf/sab/StudentMain.java \
		$(SRC_DIR)/rs/ac/bg/etf/sab/PublicTest.java \
		$(SRC_DIR)/rs/ac/bg/etf/sab/student/*.java

## Run the main application (TestRunner)
run: compile
	$(JAVA) -cp "$(CP_RUN)" $(MAIN_CLASS)

## Run JUnit public tests
test: compile
	$(JAVA) -cp "$(CP_RUN)" org.junit.runner.JUnitCore $(TEST_CLASS)

## Remove compiled output
clean:
	@if exist "$(OUT_DIR)" rmdir /S /Q "$(OUT_DIR)"
	@echo Cleaned build artifacts.

## Show available targets
help:
	@echo.
	@echo  ============================================
	@echo   SAB_Filmovi Project – Available Targets
	@echo  ============================================
	@echo.
	@echo   make              Compile all sources
	@echo   make compile      Compile all sources
	@echo   make run          Compile ^& run StudentMain (TestRunner)
	@echo   make test         Compile ^& run JUnit public tests
	@echo   make clean        Delete compiled output
	@echo   make help         Show this help message
	@echo.
