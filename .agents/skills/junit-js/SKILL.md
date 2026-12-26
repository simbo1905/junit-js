---
name: junit-js
description: >
  Guidance for running JavaScript test suites as JUnit tests inside the
  JVM using GraalVM JavaScript. Key words: JUnit Runner, GraalVM
  Polyglot, JavaScript testing, Nashorn migration, JUnit 4 and JUnit 5
---

# JUnit-JS: JUnit Runner for JavaScript Tests in the JVM

JUnit-JS lets you run plain JavaScript test files as ordinary JUnit tests
thanks to GraalVM JavaScript (GraalVM Polyglot) on Java 21+. Your JavaScript
tests join your Java tests under the same build (Maven Surefire, Gradle,
sbt) and the same IDE test runner.

## Installation

Coordinates: `org.bitbucket.thinbus:junit-js` (browse versions at
[central.sonatype.com/artifact/org.bitbucket.thinbus/junit-js/versions](https://central.sonatype.com/artifact/org.bitbucket.thinbus/junit-js/versions)).

- **Maven:**
  ```xml
  <dependency>
      <groupId>org.bitbucket.thinbus</groupId>
      <artifactId>junit-js</artifactId>
      <version>2.0.1</version>
      <scope>test</scope>
  </dependency>
  ```
- **Gradle (Groovy DSL):** `testImplementation 'org.bitbucket.thinbus:junit-js:2.0.1'`
- **Gradle (Kotlin DSL):** `testImplementation("org.bitbucket.thinbus:junit-js:2.0.1")`
- **sbt:** `libraryDependencies += "org.bitbucket.thinbus" % "junit-js" % "2.0.1" % Test`

## Minimal Example

Declare a JUnit suite listing the JavaScript test files, then run it like any
other JUnit test:

```java
import org.bitbucket.thinbus.junitjs.JSRunner;
import org.bitbucket.thinbus.junitjs.Tests;
import org.junit.runner.RunWith;

@Tests({
    "ExampleTestOne.js",
    "ExampleTestTwo.js"
})
@RunWith(JSRunner.class)
public class ExampleTestSuite { }
```

The JavaScript files can use `tests({...})` blocks; `org.junit.Assert`
assertions are imported by default:

```javascript
load("src/main/webapp/js/my-lib.js");

tests({
    thisTestShouldPass: function() {
        assert.assertEquals("One", "One");
    }
});
```

`JUnitJSUtils.js` is auto-loaded into every test context and provides
`jsAssert.assertEqualNoCoercion()`, `jsAssert.assertEqualCoercion()`, and
`newStub()` for lightweight stubbing.

## Notes and Pointers

- Requires **Java 21+** with **GraalVM JavaScript**; full round-trip
  JavaScript tests cannot run on plain HotSpot without the GraalVM JS
  engine.
- See the repository README and the example test suites in `src/test`
  for more cases (suite files deliberately include failing examples to
  demonstrate failure handling).
- The AI Skill badge at the top of the repository README links to
  `.agents/skills/junit-js/SKILL.md` (this file).
