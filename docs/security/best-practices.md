# Application starter security practices

Reviewed on 2026-12-17 for the QQQ 4.3 candidate. Review again by 2027-03-17 or before the next minor or major release, whichever comes first.

## Project and ownership

[Code owners](../../.github/CODEOWNERS) lists @KofTwentyTwo. Confirm the maintainer and the public project identity for QRun-IO/qbit-template-application.
We are applying the Product requirements while scope is pending. OpenSSF enrollment and criterion answers are unverified.
Before release, verify the project with the maintainer, record its actual project URL and link the matching badge from the README.
A project created from this starter needs its own assessment.

## Evidence and gaps

- [License](../../LICENSE) and [notices](../../NOTICE) document the source terms.
- [Contributing](../../CONTRIBUTING.md) explains how to test and sign changes. [Security](../../SECURITY.md) gives a private reporting address and response targets. Actual response times need maintainer evidence.
- [The Java tests](../../src/test/java/com/kingsrook/qbits/example/ExampleAppQBitTest.java) check host registration and configuration. The registered process changes a pending example record to processed. The local candidate suite passed 8 tests including guardrails. Run `mvn -B verify` after installing the [candidate dependencies](../../README.md).
- The [build](../../.gitea/workflows/build.yaml) disables publication. The [security workflow](../../.gitea/workflows/security.yaml) requests scans on pull requests, pushes and a weekly schedule. Required checks, hosted results and branch protection still need verification.
- [Input boundary review](fuzzing.md) covers the starter as shipped. A derivative must review its own data sources.
