
# Day 8 test: Prakash Malappa Shejale

## Q1. Same word, same object?

Prediction:
```
true
false
true
```

Reason:
s1 and s2 refer to the same object in the String pool,
whereas s3 creates a new String object.
== compares references and equals() compares content.

Actual output:
```
true
false
true
```


## Q2. The missing half

Prediction:
```
3.0
```

Reason:
Both total and count are integers. Integer division
takes place before the result is converted to double.

Actual output:
```
3.0
```

Corrected line:
```java
double average = (double) total / count;
```

Expected corrected output:
```
3.5
```

## Q3. Two labels, one object

Prediction:
```
500
500
```

Reason:
Initially, x and y refer to the same object, so changing
y.balance also changes the balance accessed through x.
When y is assigned a new object, x still refers to the
original object with balance 500.

Actual output:
```
500
500
```


## Q4. Who speaks last?

Prediction:
```
A
C
1
```

Reason:
The finally block executes before the method completes
its return. The catch block is skipped because no
exception occurs.

Actual output:
```
A
C
1
```

## Q5. The exception climbs

Prediction:
```
L2 start
L3 start
Caught in main
Done
```

Reason:
Division by zero throws an ArithmeticException.
The exception propagates from level3 to level2 and
is caught in main.

Actual output:
```
L2 start
L3 start
Caught in main
Done
```

Skipped lines:
- L3 end
- L2 end

These lines are skipped because the exception interrupts
the normal execution of both methods.

If level2 had its own try/catch:
The exception could be handled inside level2.
If it is not rethrown, L2 end would execute and
the catch block in main would not execute.

## Q6. Checked or unchecked? You decide.

### a. The railway's booking server doesn't respond.

Checked exception.

Reason:
It is an external failure that the application can
handle by retrying or informing the user.

### b. A programmer passes null as the passenger name.

Unchecked exception.

Reason:
It is a programming error caused by passing an
invalid argument.

### c. The train is full when the user tries to book.

Checked exception.

Reason:
It is an expected booking failure that can be handled
by suggesting another train or booking option.

### d. Code tries to read seat number 120 from an array
of 100 seats.

Unchecked exception.

Reason:
It is a programming error caused by accessing an
invalid array index.

## Q7. The label decides

Prediction:
The program does not compile.

Reason:
The reference variable a is declared as Animal.
The Animal class does not contain the fetch() method.

Line causing the compilation error:
```java
a.fetch();
```

Actual compilation error:
```
java: cannot find symbol
  symbol:   method fetch()
  location: variable a of type Animal
```

Expected output after commenting out a.fetch():
```
Woof
```

Reason:
The actual object is a Dog. Method overriding allows
the Dog version of sound() to execute at runtime.

Safe way to call fetch():
```java
if (a instanceof Dog) {
    ((Dog) a).fetch();
}
```

Expected output after the safe method call:
```
Woof
Fetching!
```

Actual output:
```
Woof
Fetching!
```
