package defpackage;

import android.location.LocationManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class FQ0 {
    public static String a(LocationManager locationManager) {
        return locationManager.getGnssHardwareModelName();
    }

    public static int b(LocationManager locationManager) {
        return locationManager.getGnssYearOfHardware();
    }

    public static boolean c(LocationManager locationManager) {
        return locationManager.isLocationEnabled();
    }
}
