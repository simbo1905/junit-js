# JUnit-JS :: JUnit Runner for Javascript Tests using GraalVM Polyglot

<!-- github-only:start -->
[![Build](https://github.com/simbo1905/junit-js/actions/workflows/ci.yml/badge.svg)](https://github.com/simbo1905/junit-js/actions/workflows/ci.yml)
[![Maven Central](https://img.shields.io/maven-central/v/org.bitbucket.thinbus/junit-js)](https://central.sonatype.com/artifact/org.bitbucket.thinbus/junit-js)
[![License](https://img.shields.io/badge/license-MIT-blue)](https://opensource.org/license/mit)
![Java 21+](https://img.shields.io/badge/Java-21%2B-orange)
[![AI Skill](https://img.shields.io/badge/AI-Skill-purple)](https://github.com/simbo1905/junit-js/blob/main/.agents/skills/junit-js/SKILL.md)
<!-- github-only:end -->

Copyright (c) 2000 - 2014 Benji Weber  
Copyright (c) 2015, 2019, 2025 Simon Massey

This was originally a fork of https://github.com/benjiman/junit-js to get it up onto Maven Central. That original was based on Rhino and then Nashorn on Java 8. It has since been upgraded to Java 21 on GraalVM so that JavaScript (ECMAScript) can be tested against Java.

## Major Changes

- **JUnit 5 compatibility** - upgraded to JUnit 5 with vintage mode support for side-by-side compatibility
- **Enhanced compiler warnings** - all warnings now treated as errors for improved code quality
- **Modernized test infrastructure** - supports both JUnit 4 JavaScript tests and modern JUnit 5 Java tests

## Using

See the example tests in this repo in `ExampleTestSuiteManual` that deliberately have failing tests to show that tests can fail. Its name does not match Maven Surefire's configured `*Suite`, `*Test`, and `*Tests` includes, so the build does not run it automatically; run it manually (for example, in your IDE). For more sophisticated examples, check out the tests at [thinbus-srp-js](https://bitbucket.org/simon_massey/thinbus-srp-js).

Create a test suite with annotations listing the JavaScript test files to run:

```java
import org.bitbucket.thinbus.junitjs.JSRunner;
import org.bitbucket.thinbus.junitjs.Tests;
import org.junit.runner.RunWith;

@Tests({
    "ExampleTestOne.js",
    "ExampleTestTwo.js", 
    "TestFileUnderTest.js"
})
@RunWith(JSRunner.class)
public class ExampleTestSuiteManual {
    
}
```

In the JavaScript test files:

```javascript
// Load the scripts you want to test
load("src/main/java/org/bitbucket/thinbus/junitjs/examples/FileUnderTest.js");

tests({
    // org.junit.Assert is imported by default
    thisTestShouldPass: function() {
        console.log("One == One");
        assert.assertEquals("One", "One");
    },
    
    /*
    thisTestShouldFail: function() {
        console.log("Running a failing test");
        assert.fail();
    },
    */
    
    // Object equality works with no implicit conversions
    objectEquality: function() {
        var a = { foo: 'bar', bar: 'baz' };
        var b = a;
        assert.assertEquals(a, b);
    },
    
    // JavaScript-specific comparison methods
    javascriptComparison: function() {
        // No implicit conversion (uses '===')
        jsAssert.assertEqualNoCoercion(4, 4);
        // Works with JavaScript implicit conversion (uses '==')
        jsAssert.assertEqualCoercion("4", 4);
    }
});
```

## JavaScript Utilities

The file `JUnitJSUtils.js` is automatically loaded into each test script context, providing:

- `jsAssert.assertEqualNoCoercion()` - strict equality comparison using `===`
- `jsAssert.assertEqualCoercion()` - loose equality comparison using `==`  
- `newStub()` - creates mock functions that record method invocations and parameters

See `TestFileUnderTest.js` for examples of using the stubbing functionality.

## JUnit 5 Compatibility

JUnit-JS 2.x introduces full JUnit 5 compatibility while maintaining backward compatibility with existing JUnit 4 JavaScript tests through JUnit Vintage engine:

- **Side-by-side execution** - JUnit 4 JavaScript tests and JUnit 5 Java tests run together
- **Modern test features** - supports JUnit 5 annotations, nested tests, and advanced assertions
- **Automatic engine detection** - Maven Surefire automatically detects and runs both engines

Example JUnit 5 test alongside JavaScript tests:

```java
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ModernJavaTest {

    @Test
    @DisplayName("JUnit 5 compatibility verification")
    void verifyJUnit5Compatibility() {
        assertEquals(2, "junit-js framework".split(" ").length);
    }

    @Nested
    @DisplayName("Nested test examples")
    class NestedTests {
        @Test
        void nestedTestExample() {
            assertEquals("junit-js", "junit-js");
        }
    }
}
```

## Installation / Maven Central

Browse all published versions on Maven Central: [central.sonatype.com/artifact/org.bitbucket.thinbus/junit-js/versions](https://central.sonatype.com/artifact/org.bitbucket.thinbus/junit-js/versions)

JUnit-JS is a JUnit runner that executes JavaScript test suites inside the JVM using GraalVM JavaScript, so you can test your JavaScript with the same JUnit infrastructure as your Java tests.

**Maven:**

```xml
<dependency>
    <groupId>org.bitbucket.thinbus</groupId>
    <artifactId>junit-js</artifactId>
    <version>2.0.1</version>
    <scope>test</scope>
</dependency>
```

**Gradle (Groovy DSL):**

```groovy
testImplementation 'org.bitbucket.thinbus:junit-js:2.0.1'
```

**Gradle (Kotlin DSL):**

```kotlin
testImplementation("org.bitbucket.thinbus:junit-js:2.0.1")
```

**sbt:**

```scala
libraryDependencies += "org.bitbucket.thinbus" % "junit-js" % "2.0.1" % Test
```

**Quick usage** — annotate a test suite with the JavaScript files to run and the JS runner:

```java
import org.bitbucket.thinbus.junitjs.JSRunner;
import org.bitbucket.thinbus.junitjs.Tests;
import org.junit.runner.RunWith;

@Tests({"ExampleTestOne.js", "ExampleTestTwo.js"})
@RunWith(JSRunner.class)
public class ExampleTestSuiteManual { }
```

See the [Using](#using) section above for a full example, including the JavaScript side. Running the tests requires GraalVM JavaScript on Java 21+.

