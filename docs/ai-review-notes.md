Deleted, with reasons: TC3 (duplicate of TC2), TC5 (kept in reserve, same pattern as TC4), TC6 (same result as TC4), TC7 and TC8 (invented). Write those one-line reasons in your notes, since they show your judgement.
the two edge cases the AI missed. Try spaces around the username, and the password in the wrong capital letters, then note the exact messages you see.
Add one line to docs/ai-review-notes.md: "Disabled inventory test: public demo server returned 500 twice. Re-enable when it recovers."
I asked the AI for 10 login test rows covering spaces, case, a long username, Kannada, emoji, an HTML tag and special characters.
It got 9 of 10 expected results right and 1 wrong: it assumed a trailing space would be trimmed, and the site doesn't trim it.
It also miscounted a length: I asked for 300 characters and it gave about 50, so I generated the real string myself.
Result: 10 extra data-driven checks, and a possible bug to mention to the developers (the site is case-sensitive and doesn't trim spaces, so check that this is intended).
Problems with the AI's draft (so far)
#	Mistake	Why it matters
1	Wrong selector, dropdown-menu instead of dropdown	The AI guessed an id it couldn't see
2	Started its own Playwright and browser	Ignored the shared BaseTest and the parallel setup
3	setHeadless(false)	Fails on CI, as on Day 13
4	Thread.sleep(3000)	A fixed wait; Playwright already waits automatically
5	Cleanup only on the happy path	On failure it leaked the browser and crashed at shutdown
6	No Page Object, though I asked for one	Ignored part of the prompt