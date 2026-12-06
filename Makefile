.PHONY: build run clean

build:
	@mkdir -p dist
	@find src -name "*.java" -print0 | xargs -0 javac -d dist

run: build
	@java -cp dist Main

clean:
	@rm -rf dist