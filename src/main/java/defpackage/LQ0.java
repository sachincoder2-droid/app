package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class LQ0 implements LocationListener {
    public final /* synthetic */ QQ0 a;
    public final /* synthetic */ InterfaceC2077Tz b;
    public final /* synthetic */ LocationManager c;

    public LQ0(QQ0 qq0, C2181Uz c2181Uz, LocationManager locationManager) {
        this.a = qq0;
        this.b = c2181Uz;
        this.c = locationManager;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        try {
            this.c.removeUpdates(this);
        } catch (Throwable unused) {
        }
        AtomicBoolean atomicBoolean = QQ0.c;
        this.a.m(location);
        InterfaceC2077Tz interfaceC2077Tz = this.b;
        if (interfaceC2077Tz.c()) {
            interfaceC2077Tz.l(location);
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        try {
            this.c.removeUpdates(this);
        } catch (Throwable unused) {
        }
        InterfaceC2077Tz interfaceC2077Tz = this.b;
        if (interfaceC2077Tz.c()) {
            interfaceC2077Tz.l(null);
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i, Bundle bundle) {
    }
}
