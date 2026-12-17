Deleted, with reasons: TC3 (duplicate of TC2), TC5 (kept in reserve, same pattern as TC4), TC6 (same result as TC4), TC7 and TC8 (invented). Write those one-line reasons in your notes, since they show your judgement.
the two edge cases the AI missed. Try spaces around the username, and the password in the wrong capital letters, then note the exact messages you see.
Add one line to docs/ai-review-notes.md: "Disabled inventory test: public demo server returned 500 twice. Re-enable when it recovers."
I asked the AI for 10 login test rows covering spaces, case, a long username, Kannada, emoji, an HTML tag and special characters.
It got 9 of 10 expected results right and 1 wrong: it assumed a trailing space would be trimmed, and the site doesn't trim it.
It also miscounted a length: I asked for 300 characters and it gave about 50, so I generated the real string myself.
Result: 10 extra data-driven checks, and a possible bug to mention to the developers (the site is case-sensitive and doesn't trim spaces, so check that this is intended).