run:
	@ rm -rf dist
	@ mkdir -p dist
	@ find src -name "*.java" -print0 | xargs -0 javac -d dist
	@ java -cp dist Main