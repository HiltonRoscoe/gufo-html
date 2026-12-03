# gUFO-HTML

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/html#`. Turtle prefix `html`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary. Glossary generation, content-model automata, and infoset lowering are not part of the harness. Add them here only when this specification needs them.

## Edition

HTML5, W3C Recommendation, 28 October 2014. The pinned copy is `references/REC-html5-20141028.html`. No corrigendum of that recommendation is pinned.

Also pinned, and not axiomatized: Polyglot Markup, Candidate Recommendation, 17 July 2014 (`references/CR-html-polyglot-20140717.html`), and HTML5 Differences from HTML4, Working Draft, 18 September 2014 (`references/WD-html5-diff-20140918.html`). The WHATWG HTML Living Standard is named by the catalog as the edition in force and has no dated member URL, so no latest copy is pinned.

The gate re-extracts each `.html`, `.htm`, `.xhtml`, `.xml`, and `.txt` file in `references/` and compares it with `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`. `gufo-harness-html` is already a test dependency. A PDF edition adds `com.hiltonroscoe.gufo:gufo-harness-pdf` and is not part of that comparison.

Reference rows are in `docs/clause-map.md` and are copied into the spine comment before any domain axiom. Citation individuals are in `ontology/references.ttl`. The spine does not import that module. The spine declares no domain class. `ontology/documents.ttl` declares the language, the authoring document, the element, and the parse event. `ontology/elements.ttl` declares the element types, content categories, and global attributes. `ontology/navigation.ttl`, `ontology/interaction.ttl`, `ontology/rendering.ttl`, `ontology/links.ttl`, `ontology/obsolete.ttl`, and `ontology/iana-registrations.ttl` declare the later class-shaped sections. Ordered procedures are Camille machines under `eventb/`. Web IDL and ECMAScript are not imported. `ontology/alignment.ttl` is the only module that states `markup:alignsWith`.

## Gate

```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` is the question list. A negative is an inconsistency probe or an asserted `owl:disjointWith`. A phase passes only when all of them pass. The sibling checkout `../gufo-markup` supplies the markup import.

Definitions in the Turtle are original wording. `html:specQuote` is declared and unused.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.

## Layout

```
references/                    pinned edition (PDF files are gitignored)
ontology/foundational.ttl      Phase 1 spine. Imports gUFO and markup. No domain class
ontology/foundational-abox.ttl Phase 1 examples. Empty of domain individuals
ontology/documents.ttl         Document, element, syntax, and parse classes
ontology/documents-abox.ttl    One sample document and the two media types
ontology/elements.ttl          Element types, content categories, and global attributes
ontology/elements-abox.ttl     One paragraph, one line break, and one id attribute
ontology/navigation.ttl        Browsing contexts, origins, sandbox flags, navigation, caches
ontology/navigation-abox.ttl   One browsing context, one navigation, and one cache
ontology/interaction.ttl       Focus, contenteditable, designMode, and spellcheck defaults
ontology/interaction-abox.ttl  One focused paragraph and the sample document's designMode
ontology/rendering.ttl         The being-rendered role
ontology/rendering-abox.ttl    The sample paragraph in that role
ontology/links.ttl             Hyperlinks and rel keywords
ontology/links-abox.ttl        One hyperlink and one rel attribute
ontology/obsolete.ttl          Obsolete element types
ontology/obsolete-abox.ttl     One applet element
ontology/iana-registrations.ttl  Remaining media types and the web+ scheme class
ontology/iana-registrations-abox.ttl  Those media-type individuals and one web+ scheme
ontology/alignment.ttl         Alignment to XML and SGML. Not an import
ontology/clauses.ttl           leaf manifest for the clauses this revision closes
ontology/coverage.ttl          one Coverage- entry per leaf
ontology/extracted-manifest.txt  re-extraction of references/, absent until an edition is pinned
ontology/provisions.tsv        requirement rows from that extraction
cq/                            competency-question catalogs the gate executes
docs/clause-map.md             clause to phase map, written before any class
eventb/                        Camille machines. Rodin saves are generated and gitignored
tests are under src/test/java
skills/ontology-inconsistency-triage/
ci/gate.ps1
```

Write the clause map before adding a class. Generation declares no domain class. Do not fill the empty spine with a `gufo:Kind` of `gufo:Object`. For each construct that also exists in another ontology, record import, subclass, alignment, citation, or a shared third ontology in the module comment before the axiom. Modules of this specification import one another. Do not add classes to another specification's namespace.

Each later phase is one module, one A-box, one catalog, and one gate test. A normative production is encoded, or recorded with a rationale that names an expressivity limit.
