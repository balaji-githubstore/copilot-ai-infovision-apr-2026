# GitHub MCP Cheat Sheet

## Pull Request Tasks

- Review a pull request: `Review PR 18 in owner/repo and list bugs, regressions, missing tests, and operational risks.`
- Summarize a PR quickly: `Summarize PR 18 in owner/repo, including changed files, CI status, and unresolved review threads.`
- Read PR comments: `Show review comments and open threads for PR 18 in owner/repo.`
- Post review feedback: `Create a pending review on PR 18 in owner/repo, add comments on risky changes, then submit with REQUEST_CHANGES.`
- Check PR checks: `Get check runs and combined status for PR 18 in owner/repo.`
- Inspect changed files: `List files changed in PR 18 in owner/repo and highlight the highest-risk ones.`

## Issue Tasks

- Find issues: `Search open issues in owner/repo about login failures.`
- Avoid duplicates before creating: `Search for existing issues related to Selenium login timeout in owner/repo.`
- Create an issue: `Create an issue in owner/repo for flaky Facebook login test with steps, impact, and labels.`
- Update an issue: `Add a comment to issue 42 in owner/repo with reproduction notes.`
- Close an issue properly: `Close issue 42 in owner/repo as completed and add a summary comment.`

## Branch And PR Management

- Work with branches and PRs: `Create branch fix/login-timeout in owner/repo.`
- Open a PR: `Create a draft PR from fix/login-timeout to main in owner/repo.`
- Update a PR: `Add reviewers to PR 18 in owner/repo and mark it ready for review.`
- Sync a PR branch: `Update the branch for PR 18 in owner/repo with the latest base branch.`

## Repository Content And Search

- Read repository content: `Get the contents of .github/PULL_REQUEST_TEMPLATE.md in owner/repo.`
- Check a file on a branch: `Read test_login.py from branch feature/login-fix in owner/repo.`
- Search code: `Search code in owner/repo for DriverFactory.`
- Inspect releases and tags: `List recent releases and tags for owner/repo.`

## Best Input Pattern

- Include `owner/repo`.
- Include the object type: `issue`, `PR`, `branch`, `file`, `release`.
- Include the number or exact name when known.
- State the outcome you want: `summarize`, `review`, `create`, `update`, `search`, `comment`, `close`.

## Examples For Your Repo Workflow

- `Search for open issues in owner/repo related to Facebook login failures.`
- `Review PR 27 in owner/repo with focus on pytest regressions and missing assertions.`
- `Find the PR template in owner/repo and draft a PR body for branch test/login-fix.`
- `List unresolved review threads on PR 27 in owner/repo.`
- `Create an issue in owner/repo for flaky login test in headless Chrome.`

## Limits

- Valid GitHub coordinates and permissions are still required.
- Repository changes through GitHub MCP are remote operations and separate from editing the local workspace.
- The current GitHub token setup is insecure; use a prompt or secret before relying on this workflow broadly.