# In the real life, you will use Maven, Gradle or Ant ;-)

JAVAC=javac
JFLAGS=-g
JAVADOC=javadoc
RM=rm

.PHONY: all doc clean

all: Sum.class Telegram.class Truncation.class

Sum.class: Sum.java
	$(JAVAC) $(JFLAGS) $^

Telegram.class: Telegram.java
	$(JAVAC) $(JFLAGS) $^

Truncation.class: Truncation.java
	$(JAVAC) $(JFLAGS) $^

doc:
	$(JAVADOC) *.java
	
clean:
	$(RM) *.class