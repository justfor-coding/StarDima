# Server Connectivity Test Report

**Result:** backend hosts reachable from the audit host; app-level authenticated operations BLOCKED; Android guest had no network

## Scope

Verify that the modified app still targets the original backend, test reachability where possible, and distinguish:

- backend reachable,
- authentication successful,
- backend operations verified,
- access blocked by credentials or guest networking.

No tokens, passwords, API secrets, or personal account data are included in this report.

## Host-level reachability

Probes were run from the audit host with `curl` (TLS verification enabled) and `getent`:

| URL | HTTP | DNS | TLS | Result |
|---|---:|---:|---:|---|
| `https://jcartoon.top/` | 200 | 0.036 s | 0.083 s | Reachable |
| `https://jcartoon.top/api/tabs?all=1` | 404 | 0.035 s | 0.072 s | Route not confirmed |
| `https://stardima.app/` | 200 | 0.072 s | 0.102 s | Reachable |
| `https://v2.one2auth.com/` | 200 | 0.020 s | 0.074 s | Reachable |

The 404 on `/api/tabs` means the public host responded, but that exact host/path is not proven to be the app's API base. The app obtains its server URL from Firebase Remote Config and stores it in secure settings; it is not hardcoded to a testable public route.

## Static backend-preservation checks

The modified APK still uses the original networking stack:

- `ApiClient` builds Retrofit with `BaseUrlInterceptor`, `NetworkInterceptor`, and Gson.
- `BaseUrlInterceptor` rewrites the placeholder host to the server URL from secure settings.
- It adds the original `X-Timestamp`, `X-Secure-Token`, `Accept-Language`, `Accept-Country`, `X-Platform`, `X-Device`, `X-App-Version`, and app-name headers.
- `NetworkInterceptor` maps connection, DNS, timeout, TLS, and I/O failures to user-facing Arabic errors.
- No mock server, fake response, or replacement base URL was introduced.

## Android guest networking

The Android 15 emulator had no usable network:

```text
ping -c 1 8.8.8.8  -> connect: Network is unreachable
ping -c 1 google.com -> ping: unknown host google.com
ip route -> only 10.0.2.0/24, no default route
eth0 -> UP with 10.0.2.15/24, but no policy/default route
```

A root shell was obtained and `eth0` was brought up with a static address, but the guest still had no default route and DNS remained unavailable. ConnectivityService reported no validated active network. This is an emulator networking failure, not an app failure.

## App behavior under failure

The fixed app handled the failure correctly:

```text
HomeViewModel: Network request failed
HomeViewModel: com.stardima.network.UserFriendlyException:
تعذر الوصول إلى الخادم، يرجى التحقق من اتصال الإنترنت والمحاولة لاحقاً.
```

The process stayed alive and rendered the empty home state. There was no unhandled network exception or crash.

## What could not be tested

| Operation | Status | Reason |
|---|---|---|
| Login | BLOCKED | No guest network; no test account |
| Logout | BLOCKED | No authenticated session |
| Account authentication | BLOCKED | Same |
| API request/response parsing with real data | BLOCKED | No reachable guest route |
| VIP synchronization | BLOCKED | No authenticated session |
| Gold coin synchronization | BLOCKED | No authenticated session |
| Daily mission synchronization | BLOCKED | No authenticated session |
| Reward claim synchronization | BLOCKED | No authenticated session |
| Offline behavior | PASS | Error handled, UI remained alive |
| Backend reachable at host | PASS | Public hosts returned 200 |
| Backend operations verified | BLOCKED | No credentials/guest network |

## Interpretation

- **Backend reachable:** yes at the host level for `jcartoon.top`, `stardima.app`, and `v2.one2auth.com`.
- **Backend authentication successful:** not tested; no account credentials.
- **Backend operations successfully verified:** no.
- **Blocked by missing credentials/guest networking:** yes for all authenticated flows.

No claim is made that login, VIP, coins, or quests work. The app still points at the original backend and handles an unreachable network gracefully, but end-to-end server behavior remains unverified.
