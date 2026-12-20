Your three answers are the data we needed, and they show temperature clearly.

What your results show
	Answer 1	Answer 2	Answer 3
Same core idea?	Account lockout	Account lockout	Account lockout
Format	Bullet list	One paragraph	Bullet list
Different details	CAPTCHA, cool-down	"Brute-force protection"	"Counter doesn't carry over to another user"
The meaning stayed stable. All three chose lockout after repeated failed logins.
The wording and details changed every time. No two answers are the same, and each adds something the others don't.
If you had written a test that expects the exact text of answer 1, it would fail on answers 2 and 3, and nothing would be wrong with the AI. A test that checks whether the answer mentions "lock" would pass on all three.

That is the lesson of temperature for testing a chatbot: check meaning and rules, not exact words. In code it looks like this:

java
String answer = chatbot.ask("Give me one test idea for a login page.");
Assert.assertTrue(answer.toLowerCase().contains("lock"),
    "Expected a lockout idea, got: " + answer);
Two other things hidden in your results
This is your Day 16 mistake, repeated. Lockout is a good idea for a real application, but the practice login site you tested has no lockout, which is why you deleted that case. The AI gave a sensible general answer that didn't fit your specific context. Context is what the AI lacks, and you supply.
All three answers assumed Selenium, but your framework uses Playwright. The AI guessed your tools. That is a small hallucination about you, which you can fix by stating your stack in the prompt.

Your observation is correct, and it points to a stronger finding than the one you made.

What your results show
	First ask	Second ask
A (vague prompt)	Brief	More detailed
B (precise prompt)	"Invalid username or password."	The same sentence
Vague prompt (A): the idea stayed the same, a valid login that lands on the dashboard, but the length and detail changed. That is temperature.
Precise prompt (B): the answer was identical both times, because the 15-word limit and "name the exact error" left the AI very little room to vary.

So the tighter the prompt, the more stable and testable the answer. It is also the reason your Day 16 prompts worked well. When you test a chatbot, tight prompts give you repeatable tests, and you can still run a few loose ones to see how it behaves.

A catch in answer B

The AI expected the error "Invalid username or password." But on the practice site you tested, the real message is Your password is invalid!. The AI named a confident, specific message that is wrong for that site. This is the same pattern as Day 18, and it leads straight into experiment 3: a precise-sounding answer is not automatically a true one.

Your spoken answer

Your explanation was nearly word for word right, and the three-part logic is clear: randomness, so no exact-sentence matching, so check the meaning. Two tiny fixes:

"its words", not "world". The dictation heard "world", so stress the w and the s at the end of "words".
Add a short pause after "for example", and say "whether the answer mentions a lockout" as one phrase.

Clean version:

"An AI chatbot picks its words with some randomness, so the same question can get different answers. That means I can't test a chatbot by matching exact sentences. I check the meaning, for example whether the answer mentions a lockout."

That is a ready interview answer. You can use it as it is.

3. How do I use page.autoHeal() in Playwright for Java? Give a code example.

page.autoHeal() doesn't exist in Playwright for Java. Playwright's Page API has no built-in self-healing method, so that call won't compile. Self-healing in Playwright comes from other places:

Add one short paragraph per experiment to docs/llm-basics-notes.md:

# LLM Basics Notes

## Experiment 1: Temperature

Asking the same question three times gave three different answers that all carried the same core idea. Because the wording changes from run to run, tests for LLM output should check the meaning of the answer, not the exact words.

## Experiment 2: Prompt wording

A vague prompt produced answers that varied in level of detail. A precise prompt gave an identical answer both times, but the error message it expected still did not match the real site. Precise prompts make output more consistent, yet the output still has to be verified against the actual application.

## Experiment 3: Hallucination

The AI correctly said that `page.autoHeal()` does not exist in Playwright for Java instead of inventing an answer. In the 12-methods check, all 12 of the 12 listed `Locator` methods were real, so no hallucinated methods were found.

Hallucination: asked about the non-existent page.autoHeal(), the AI correctly said it doesn't exist. Asked for 12 Locator methods, all 12 were real (checked in Eclipse), with one loose description (fill does not type keystrokes). Conclusion: well-known APIs are mostly reliable, so a hallucination test needs trap questions about things that don't exist.


