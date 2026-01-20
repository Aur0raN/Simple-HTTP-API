package com.shezan.assessment.service

import spock.lang.Specification

class GreetingServiceSpec extends Specification {

    GreetingService greetingService

    def setup() {
        greetingService = new GreetingService()
    }

    def "should return success result with greeting when name starts with A-M"() {
        when:
        def result = greetingService.processGreeting(name)

        then:
        result.success
        result.message == expectedMessage

        where:
        name      || expectedMessage
        "alice"   || "Hello Alice"
        "Alice"   || "Hello Alice"
        "Bob"     || "Hello Bob"
        "charlie" || "Hello Charlie"
        "Mike"    || "Hello Mike"
        "mary"    || "Hello Mary"
        " mary"   || "Hello Mary"
    }

    def "should return failure result when name starts with N-Z"() {
        when:
        def result = greetingService.processGreeting(name)

        then:
        !result.success
        result.message == "Invalid Input"

        where:
        name << ["nancy", "Nancy", "Oscar", "peter", "Zoe", "xavier"]
    }

    def "should return failure result when name is empty"() {
        when:
        def result = greetingService.processGreeting("")

        then:
        !result.success
        result.message == "Invalid Input"
    }

    def "should return failure result when name is null"() {
        when:
        def result = greetingService.processGreeting(null)

        then:
        !result.success
        result.message == "Invalid Input"
    }

    def "should handle edge case names correctly"() {
        when:
        def result = greetingService.processGreeting(name)

        then:
        result.success == expectedSuccess
        if (expectedSuccess) {
            result.message != null
        } else {
            result.message == "Invalid Input"
        }

        where:
        name     || expectedSuccess
        "a"      || true
        "z"      || false
        "M"      || true
        "N"      || false
        "123"    || false
        null     || false
        "123abc" || false
        "!@#%"   || false
    }
}
