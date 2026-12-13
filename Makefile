SRC = src/Aes.java src/Start.java

all: out/Aes.class

out/Aes.class: $(SRC)
	javac -encoding UTF-8 -d out $(SRC)

run: all
	java -cp out Aes

clean:
	rm -rf out

.PHONY: all run clean
