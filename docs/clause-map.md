# HTML5, W3C Recommendation, 28 October 2014

The tracked edition is the W3C Recommendation of 28 October 2014, `https://www.w3.org/TR/2014/REC-html5-20141028/`. The pinned copy is `references/REC-html5-20141028.html`. No corrigendum of that recommendation is pinned.

The spine declares no domain class. The document module declares the language, the authoring document, the element, and the parse event. The rows below were fixed before those axioms. They are copied into the comment of `ontology/foundational.ttl` and, where the row is a citation, into `ontology/references.ttl`. The spine imports `http://purl.org/nemo/gufo#` and `https://hiltonroscoe.com/ns/gufo/markup#` only. Those two imports are not reference-table rows.

## Other pinned documents

| Document | Pin | Row |
|---|---|---|
| Polyglot Markup, W3C Candidate Recommendation, 17 July 2014 | `references/CR-html-polyglot-20140717.html` | Catalog member. Not tracks. A Candidate Recommendation is recorded by date and is not axiomatized. |
| HTML5 Differences from HTML4, W3C Working Draft, 18 September 2014 | `references/WD-html5-diff-20140918.html` | Catalog member. The recommendation's own bibliographic entry is the undated latest-version link. The pinned copy is this dated Working Draft. Not axiomatized. |
| WHATWG HTML Living Standard | No dated member URL is in the catalog. No file is pinned. | The catalog calls this the edition in force and says a later crawl adds the node. An undated latest copy is not a pin. T4. No ontology. Not an import. |

## How a row was chosen

The first matching test is the row. A cited edition matches a modeled edition only when both name the same document, the same edition, and the same date, and the entry is not an alternative. "Latest version" does not match. An undated `/TR/` link does not match the dated edition an ontology models.

gUFO and markup are imported. XDM, the function library, serialization, and the grove are not documents this recommendation incorporates. The spine does not import them.

| Document | Cited edition | Ontology and modeled edition | Test and row |
|---|---|---|---|
| XML | Extensible Markup Language, undated `http://www.w3.org/TR/xml/` | `https://hiltonroscoe.com/ns/gufo/xml#` models XML 1.0 Fifth Edition, 26 November 2008 | T2. Citation. Not an import. Not a subclass. The HTML syntax is a separate language: an XML document matches the XML document production and its well-formedness constraints, and an HTML document in the HTML syntax does not. `markup:alignsWith` waits until this ontology has a class. |
| Namespaces in XML | undated `http://www.w3.org/TR/xml-names/` | `https://hiltonroscoe.com/ns/gufo/xmlns#` models Namespaces in XML 1.0 Third Edition, 8 December 2009 | T2. Citation. Not an import. Not a subclass. The HTML syntax is not namespace-well-formed XML. |
| XML Base | undated `http://www.w3.org/TR/xmlbase/` | `https://hiltonroscoe.com/ns/gufo/xmlbase#` models XML Base (Second Edition), 28 January 2009 | T2. Citation. Not an import. |
| SGML | Named in the text, which says neither authoring format is an SGML application. No dated ISO 8879 bibliographic entry. | `https://hiltonroscoe.com/ns/gufo/sgml#` models ISO 8879:1986, with Cor.1:1996 and Cor.2:1999 | T2. Citation. Not an import. Not a subclass. An HTML document is not an SGML document. |
| XML Information Set | Section 8.2.7 names an infoset and gives no date | `https://hiltonroscoe.com/ns/gufo/infoset#` models XML Information Set (Second Edition), 4 February 2004 | T2. Citation. Not an import. An information item is not an HTML element. This ontology does not declare information-item classes. The infoset is not one of the four named shared models. |
| RFC 3986 and RFC 3987 | The URL reference names both, and a separate URL specification, as alternatives for strict URLs | `https://hiltonroscoe.com/ns/gufo/uri#` models RFC 3986, STD 66, January 2005. `https://hiltonroscoe.com/ns/gufo/iri#` models RFC 3987, January 2005 | T2 for each. The cited edition is the alternative set, so it is not equal to either modeled edition. Not an import. Not a subclass. An HTML URL is not an RFC 3986 URI. |
| URL | undated `http://www.w3.org/TR/url/`, and the undated WHATWG URL address named as ongoing work | No ontology on main | T4. Citation. Not an import. No URL-parser class is declared here. |
| DOM | undated `http://www.w3.org/TR/dom/` | No ontology on main. `https://hiltonroscoe.com/ns/gufo/dom#` is not imported. | T4. Citation. Not an import. Classes of that document are not declared here. |
| DOM Level 2 Events, or DOM Level 3 Events | undated Level 2 Events, or a Level 3 Events editor's draft | No ontology on main | T4. The entry names an alternative. Not an import. |
| CSS 2.1 | undated `http://www.w3.org/TR/CSS2/` | No ontology on main | T4. Citation. Not an import. |
| Selectors | undated `http://www.w3.org/TR/selectors/` | No ontology on main | T4. Citation. Not an import. |
| SVG | SVG 1.1 (Second Edition), undated `http://www.w3.org/TR/SVG/` | `https://hiltonroscoe.com/ns/gufo/svg2#` models SVG 2, Candidate Recommendation Snapshot, 6 October 2026, and does not axiomatize SVG 1.1 | T2. Citation. Not an import. |
| MathML | Mathematical Markup Language (MathML), undated `http://www.w3.org/TR/MathML/` | `https://hiltonroscoe.com/ns/gufo/mathml#` models MathML Core, Candidate Recommendation Snapshot, 24 June 2025 | T2. Citation. Not an import. |
| XPath 1.0 | XML Path Language (XPath) Version 1.0, `http://www.w3.org/TR/1999/REC-xpath-19991116` (16 November 1999) | `https://hiltonroscoe.com/ns/gufo/xpath10#` models that recommendation | Editions match, so T2 does not apply. Sections 2.2.4 and 4.11.3.1 name XPath. Naming it is not an XPath expression. T4. Not an import. Not a subclass of an XPath node class. |
| XSLT 1.0 | Non-normative. XSL Transformations (XSLT) Version 1.0, 16 November 1999 | `https://hiltonroscoe.com/ns/gufo/xslt30#` models XSLT 3.0, 8 June 2017 | T2. Citation. Not an import. An HTML template element is not an XSLT template. |
| ABNF | IETF STD 68, undated `std68.txt` | `https://hiltonroscoe.com/ns/gufo/abnf#` models RFC 5234, STD 68, January 2008 | T2. The undated STD link is not that dated RFC. Not an import. |
| BCP 47 | Tags for Identifying Languages; Matching of Language Tags, undated `bcp47.txt` | `https://hiltonroscoe.com/ns/gufo/bcp47#` models RFC 5646 (September 2009) and RFC 4647 (September 2006) | T2. Citation. Not an import. No second language-tag class. |
| Charmod | Non-normative. Fundamentals, undated `http://www.w3.org/TR/charmod/` | `https://hiltonroscoe.com/ns/gufo/charmod#` models the Recommendation of 15 February 2005 | T2. Citation. Not an import. |
| Encoding | undated `http://www.w3.org/TR/encoding/` | No ontology | T4. Section 2.2.2 uses that specification's decoder terms. Those terms are not declared here. |
| RFC 3629 | RFC 3629 | `https://hiltonroscoe.com/ns/gufo/utf8#` models RFC 3629, STD 63, November 2003 | Editions match. The decoder term is the Encoding specification's, not a class of this ontology. Naming RFC 3629 is not that decoder. T4. Not an import. |
| RFC 7303 | RFC 7303, XML Media Types, July 2014 | `https://hiltonroscoe.com/ns/gufo/xmlmedia#` models that RFC | Editions match. No owner axiom is false of a media type, and this specification does not need a new media-type class. T5, same construct. The spine imports that ontology. `text/html` and `application/xhtml+xml` are individuals of `xmlmedia:MediaType`. |
| Web IDL, ECMAScript 5.1, HTTP/1.1 (RFC 7230 through RFC 7235), Unicode | Undated or an unmodeled snapshot, as in the register below | No ontology on main | T4. Citation. Not an import. No classes of those documents are declared here. |

Every other normative reference in the register is T4: no ontology on main models that cited edition, or the entry only names the document. No classes of that document are declared in this namespace. Non-normative references are not incorporated, except Charmod and XSLT 1.0, which are the T2 rows above because an ontology of a different edition is on main.

ISO 8601 is non-normative in this recommendation. No local text. It stays a citation.

## Normative register

| Label | Cited edition used for the test | Row |
|---|---|---|
| [ABNF] | ABNF, IETF STD 68, undated std68.txt | T2. `https://hiltonroscoe.com/ns/gufo/abnf#` |
| [ABOUT] | The 'about' URI scheme | T4 |
| [ARIA] | Accessible Rich Internet Applications (WAI-ARIA) | T4 |
| [ARIAIMPL] | WAI-ARIA 1.0 User Agent Implementation Guide | T4 |
| [BCP47] | Tags for Identifying Languages; Matching of Language Tags, undated bcp47.txt | T2. `https://hiltonroscoe.com/ns/gufo/bcp47#` |
| [BIDI] | UAX #9: Unicode Bidirectional Algorithm | T4 |
| [CANVAS2D] | HTML Canvas 2D Context, or HTML Canvas 2D Context, Level 2 Nightly | T4 |
| [CLDR] | Unicode Common Locale Data Repository | T4 |
| [COOKIES] | HTTP State Management Mechanism | T4 |
| [CORS] | Cross-Origin Resource Sharing | T4 |
| [CSS] | Cascading Style Sheets Level 2 Revision 1, undated http://www.w3.org/TR/CSS2/ | T4 |
| [CSSATTR] | CSS Styling Attribute Syntax | T4 |
| [CSSCOLOR] | CSS Color Module Level 3 | T4 |
| [CSSIMAGES] | CSS Image Values and Replaced Content Module Level 3, or CSS Image Values and Replaced Content Module | T4 |
| [CSSOM] | Document Object Model (DOM) Level 2 Style, or Cascading Style Sheets Object Model (CSSOM) | T4 |
| [CSSOMVIEW] | Document Object Model (DOM) Level 2 Style, or CSSOM View Module | T4 |
| [DOM] | DOM, undated latest-version link http://www.w3.org/TR/dom/ | T4 |
| [DOMEVENTS] | DOM Level 2 Events, undated, or DOM Level 3 Events, an editor's draft | T4 |
| [DOMPARSING] | DOM Parsing and Serialization | T4 |
| [ECMA262] | ECMAScript Language Specification, ES5.1 snapshot named by the bibliographic URL | T4 |
| [ENCODING] | Encoding, undated http://www.w3.org/TR/encoding/ | T4 |
| [EVENTSOURCE] | Server-Sent Events | T4 |
| [FILEAPI] | File API | T4 |
| [HTTP] | HTTP/1.1, the set RFC 7230 through RFC 7235 | T4 |
| [IANAPERMHEADERS] | Permanent Message Header Field Names | T4 |
| [JPEG] | JPEG File Interchange Format | T4 |
| [MATHML] | Mathematical Markup Language (MathML), undated http://www.w3.org/TR/MathML/ | T2. `https://hiltonroscoe.com/ns/gufo/mathml#` |
| [MEDIAFRAG] | Media Fragments URI 1.0 | T4 |
| [MIMESNIFF] | Media Type Sniffing | T4 |
| [MNG] | MNG (Multiple-image Network Graphics) Format | T4 |
| [MPEG2] | ISO/IEC 13818-1: Information technology — Generic coding of moving pictures and associated audio information: Systems | T4 |
| [MPEG4] | ISO/IEC 14496-12: ISO base media file format | T4 |
| [MQ] | Media Queries | T4 |
| [OGGSKELETONHEADERS] | SkeletonHeaders | T4 |
| [OPENSEARCH] | Autodiscovery in HTML/XHTML | T4 |
| [ORIGIN] | The Web Origin Concept | T4 |
| [PNG] | Portable Network Graphics (PNG) Specification, undated http://www.w3.org/TR/PNG/ | T4 |
| [PSL] | Public Suffix List | T4 |
| [PROGRESS-EVENTS] | Progress Events | T4 |
| [RFC1034] | Domain Names - Concepts and Facilities | T4 |
| [RFC1123] | Requirements for Internet Hosts -- Application and Support | T4 |
| [RFC2046] | Multipurpose Internet Mail Extensions (MIME) Part Two: Media Types | T4 |
| [RFC2119] | Key words for use in RFCs to Indicate Requirement Levels | T4 |
| [RFC2318] | The text/css Media Type | T4 |
| [RFC2388] | Returning Values from Forms: multipart/form-data | T4 |
| [RFC2397] | The "data" URL scheme | T4 |
| [RFC3279] | Algorithms and Identifiers for the Internet X.509 Public Key Infrastructure Certificate and Certificate Revocation List (CRL) Profile | T4 |
| [RFC3447] | Public-Key Cryptography Standards (PKCS) #1: RSA Cryptography Specifications | T4 |
| [RFC3676] | The Text/Plain Format and DelSp Parameters | T4 |
| [RFC3629] | RFC 3629 | T4 |
| [RFC3986] | RFC 3986, named with RFC 3987 and a separate URL specification as alternatives | T2. `https://hiltonroscoe.com/ns/gufo/uri#` |
| [RFC3987] | RFC 3987, named with RFC 3986 and a separate URL specification as alternatives | T2. `https://hiltonroscoe.com/ns/gufo/iri#` |
| [RFC4395] | Guidelines and Registration Procedures for New URI Schemes | T4 |
| [RFC4648] | The Base16, Base32, and Base64 Data Encodings | T4 |
| [RFC5280] | Internet X.509 Public Key Infrastructure Certificate and Certificate Revocation List (CRL) Profile | T4 |
| [RFC5322] | Internet Message Format | T4 |
| [RFC5890] | Internationalizing Domain Names in Applications (IDNA) | T4 |
| [RFC6266] | Use of the Content-Disposition Header Field in the Hypertext Transfer Protocol (HTTP) | T4 |
| [RFC6381] | The 'Codecs' and 'Profiles' Parameters for "Bucket" Media Types | T4 |
| [RFC7303] | RFC 7303 | T5 |
| [SELECTORS] | Selectors, undated http://www.w3.org/TR/selectors/ | T4 |
| [SRGB] | IEC 61966-2-1: Multimedia systems and equipment — Colour measurement and management — Part 2-1: Colour management — Default RGB colour space — sRGB | T4 |
| [SVG] | Scalable Vector Graphics (SVG) 1.1 (Second Edition), undated latest-version link http://www.w3.org/TR/SVG/ | T2. `https://hiltonroscoe.com/ns/gufo/svg2#` |
| [TYPEDARRAY] | Typed Array Specification | T4 |
| [UNICODE] | The Unicode Standard, undated http://www.unicode.org/versions/ | T4 |
| [URL] | URL, undated http://www.w3.org/TR/url/, and the undated WHATWG URL address | T4 |
| [WEBIDL] | Web IDL, undated http://www.w3.org/TR/WebIDL/ | T4 |
| [WEBMSG] | Web Messaging | T4 |
| [WEBMCG] | WebM Container Guidelines | T4 |
| [WEBSTORAGE] | Web Storage | T4 |
| [WSP] | The WebSocket protocol | T4 |
| [X690] | Recommendation X.690 — Information Technology — ASN.1 Encoding Rules — Specification of Basic Encoding Rules (BER), Canonical Encoding Rules (CER), and Distinguished Encoding Rules (DER) | T4 |
| [XML] | Extensible Markup Language, undated latest-version link http://www.w3.org/TR/xml/ | T2. `https://hiltonroscoe.com/ns/gufo/xml#` |
| [XMLBASE] | XML Base, undated latest-version link http://www.w3.org/TR/xmlbase/ | T2. `https://hiltonroscoe.com/ns/gufo/xmlbase#` |
| [XMLNS] | Namespaces in XML, undated latest-version link http://www.w3.org/TR/xml-names/ | T2. `https://hiltonroscoe.com/ns/gufo/xmlns#` |
| [XPATH10] | XML Path Language (XPath) Version 1.0, 16 November 1999 | T4 |

## Phases

| Phase | Module | What this revision does |
|---|---|---|
| P1 | `ontology/foundational.ttl` | Spine. No domain class. Reference rows only. |
| P1 | `ontology/references.ttl` | Citation records. Not imported by the spine. |
| P2 | `ontology/documents.ttl` | Language, recommendation, authoring document, element type, attribute, processor, and parse event. `text/html` and `application/xhtml+xml` are `xmlmedia:MediaType`. |
| P2 | `ontology/alignment.ttl` | `markup:alignsWith` to the XML and SGML document and element. Not an import. |
| P3 | `ontology/elements.ttl` | Element types from section 4, the content categories of section 3.2.4.1, the global attributes of section 3.2.5, and the math and svg elements as HTML content. A category stated only under a condition is not a subclass. A content model that is one category, or one category plus a descendant ban, is an axiom. A content model that names one order is the child-sequence machine under `eventb/html-child-seq/`. A model with two alternatives has no single order equation. |
| P4 | `ontology/navigation.ttl` | Browsing contexts, origins, the closed sandbox-flag set, session history, the navigation event, and application caches. A browsing context is not the document. Navigation is an event. Page load, history traversal, and cache selection are Camille machines under `eventb/`. URL parsing and HTTP fetch stay recorded. |
| P4 | `ontology/interaction.ttl` | The focus role, the contenteditable keywords and states, the designMode states, and the spellcheck defaults. Sequential focus movement is the focus machine under `eventb/html-focus/`. Activation, inert nodes, and the editing-command vocabulary stay recorded. Web IDL is not imported. |
| P4 | `ontology/rendering.ttl` | The being-rendered role is the render machine under `eventb/html-render/`. The CSS user-agent style sheet and presentational hints stay recorded. CSS is not imported. |
| P4 | `ontology/links.ttl` | The hyperlink role, the rel attribute, and the rel keywords, including an open set of other link types. Following a hyperlink, downloading a resource, rel tokenization, and the noreferrer, prefetch, and stylesheet effects stay recorded. |
| P4 | `ontology/obsolete.ttl` | The obsolete element types. They are disjoint from the conforming element types. Restricted attribute values and the Web IDL additions in section 11.3.4 stay recorded. |
| P4 | `ontology/iana-registrations.ttl` | `multipart/x-mixed-replace`, `application/x-www-form-urlencoded`, and `text/cache-manifest` are `xmlmedia:MediaType`. `web+` is a scheme-name class and not a closed list. |
| Later | Ordered procedures | Parsing, tree construction, hyperlink following, media loading, and form submission are Camille machines under `eventb/`. Tokenizer state succession, the per-element child sequence, and the form entry list are machines there too. Each one names an event and an after-state. Navigation steps other than following, focus movement, and the being-rendered walk are Camille machines under `eventb/`. Activation, inert nodes, editing commands, and the CSS user-agent style sheet stay recorded. They are not classes. |
| Later | Section 6, web application APIs | Web IDL and ECMAScript have no ontology. Those leaves, when opened, are recorded and the rationale names that missing owner. This revision does not import either ontology. |
| Later | Section 8.2, the tokenizer | Section 8.2.4 is the token-step machine under `eventb/html-token-states/`. The carrier contains every tokenizer state, and the character-reference procedure is a named step. The successor is a total function of the current state and the input symbol, and the offset advances along the input. |
| Later | Section 8.2.7, infoset coercion | The T2 infoset row. The coercion is not an information item. |
| Not a phase | Polyglot and the differences draft | Pinned and recorded. Not axiomatized. |

## Leaves

The extractor's section tree, production identifiers, and requirement rows are `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`. `ontology/clauses.ttl` lists the leaves this revision closes. A later leaf is added with the phase that axiomatizes it.

The recommendation's conformance clause gives its lowercase requirement words the force of the RFC 2119 words and says they are not written in uppercase. The gate's extractor, for this `w3c` policy, records the uppercase words. Those sentences are not the whole requirement set. Section 2.2 is recorded because the levels belong to the markup module.

## Type and token

Settled here, before any class axiom. An element type is a powertype over elements: `gufo:categorizes`, with both punning facets asserted on each specific type. A content category is a subkind of element. Membership that the element's own Categories field states only under a condition is not a subclass. Metadata is not a subclass of flow content, and interactive content is not a subclass of phrasing content. A document is a functional complex of this namespace, not an SGML document and not an XML document. A parse of the HTML syntax is an event. The processor is an object. The language is an abstract individual and a `markup:FormalLanguage`. The recommendation is an object and a `markup:Recommendation`. A media type is `xmlmedia:MediaType`, not a second class. A URL is not an individual of the RFC 3986 URI class. A browsing context is an object, and it is not the document it presents. Navigation is an event. An origin is an abstract individual, either opaque or a scheme-host-port tuple, and it is not an RFC 3986 URI. A sandbox flag is one of a closed set of abstract individuals. Focus and being-rendered are roles of an element. A rel keyword is an abstract individual, and the set of link types is not closed. An obsolete element type is an element type authors must not use.
