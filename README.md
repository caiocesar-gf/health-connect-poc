# Health Connect PoC

Proof of concept for reading health data from Android Health Connect SDK.

## Goal

Explore which Health Connect record types are accessible at runtime and which data points can be surfaced without a network layer.

## What it reads

| Record type | Status |
|---|---|
| `ExerciseSessionRecord` | ✅ Read |
| `HeartRateRecord` | ✅ Read (matched per session) |
| `StepsRecord` | ✅ Aggregated |
| `DistanceRecord` | ✅ Aggregated |
| `TotalCaloriesBurnedRecord` | ✅ Aggregated |
| `ActiveCaloriesBurnedRecord` | ✅ Aggregated |
| `SleepSessionRecord` | ✅ Read |
| `WeightRecord` | ✅ Read |
| `BodyFatRecord` | ✅ Read |
| `HeightRecord` | ✅ Read (source-dependent — Garmin does not write this) |
| `SpeedRecord` | ⚠️ Exists in SDK, not read in this PoC |
| `ElevationGainedRecord` | ⚠️ Exists in SDK, not read in this PoC |
| `CyclingPedalingCadenceRecord` | ⚠️ Exists in SDK, not read in this PoC |
| `FloorsClimbedRecord` | ⚠️ Exists in SDK, not read in this PoC |
| `SwimmingStrokesRecord` | ❌ Not available in HC 1.1.0-rc01 |

## What Health Connect does not support

Unlike Apple HealthKit, Health Connect has no **characteristic types** — static profile data about the user. The following cannot be read from HC regardless of SDK version:

- `biological_sex`
- `date_of_birth`
- `pregnant` / `lactating`

These would need to be collected via a manual form.

## Stack

- Kotlin + Jetpack Compose
- Health Connect SDK `1.1.0-rc01`
- Koin 3.5.6
- Clean Architecture (domain / data layers)
- No network layer

## Permissions required

Declared in `AndroidManifest.xml`:

```
READ_EXERCISE, READ_HEART_RATE, READ_STEPS, READ_DISTANCE,
READ_TOTAL_CALORIES_BURNED, READ_ACTIVE_CALORIES_BURNED,
READ_SPEED, READ_ELEVATION_GAINED, READ_CYCLING_PEDALING_CADENCE,
READ_FLOORS_CLIMBED, READ_SLEEP, READ_WEIGHT, READ_BODY_FAT, READ_HEIGHT
```

## Running

1. Install [Health Connect](https://play.google.com/store/apps/details?id=com.google.android.apps.healthdata) on the device
2. Sync a health data source (e.g. Garmin Connect, Samsung Health)
3. Build and run the app — it will request permissions and display available data
