package defpackage;

import android.app.NotificationManager;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.net.wifi.WifiManager;
import android.provider.Settings;

/* JADX INFO: renamed from: Fq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0589Fq2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ R82 U;
    public final /* synthetic */ boolean V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0589Fq2(Context context, R82 r82, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = r82;
        this.V = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0589Fq2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0589Fq2 c0589Fq2 = new C0589Fq2(this.T, this.U, this.V, interfaceC4174fU);
        c0589Fq2.S = obj;
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Object nu2;
        Gg3.i(obj);
        Context applicationContext = this.T.getApplicationContext();
        try {
            int iOrdinal = this.U.ordinal();
            Object obj2 = null;
            boolean zPutInt = false;
            boolean z = this.V;
            if (iOrdinal == 0) {
                Object systemService = applicationContext.getSystemService("wifi");
                WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
                if (wifiManager != null && wifiManager.setWifiEnabled(z)) {
                    zPutInt = true;
                }
                nu1 = Boolean.valueOf(zPutInt);
            } else if (iOrdinal != 1) {
                if (iOrdinal == 8) {
                    zPutInt = Settings.System.putInt(applicationContext.getContentResolver(), "accelerometer_rotation", z ? 1 : 0);
                } else if (iOrdinal == 10) {
                    Object systemService2 = applicationContext.getSystemService("notification");
                    NotificationManager notificationManager = systemService2 instanceof NotificationManager ? (NotificationManager) systemService2 : null;
                    if (notificationManager != null) {
                        notificationManager.setInterruptionFilter(z ? 2 : 1);
                    }
                    if (notificationManager != null) {
                        zPutInt = true;
                    }
                }
                nu1 = Boolean.valueOf(zPutInt);
            } else {
                try {
                    Object systemService3 = applicationContext.getSystemService("bluetooth");
                    BluetoothManager bluetoothManager = systemService3 instanceof BluetoothManager ? (BluetoothManager) systemService3 : null;
                    nu2 = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
                } catch (Throwable th) {
                    nu2 = new NU1(th);
                }
                if (!(nu2 instanceof NU1)) {
                    obj2 = nu2;
                }
                BluetoothAdapter bluetoothAdapter = (BluetoothAdapter) obj2;
                if (bluetoothAdapter != null) {
                    if (z ? bluetoothAdapter.enable() : bluetoothAdapter.disable()) {
                        zPutInt = true;
                    }
                }
                nu1 = Boolean.valueOf(zPutInt);
            }
        } catch (Throwable th2) {
            nu1 = new NU1(th2);
        }
        return nu1 instanceof NU1 ? Boolean.FALSE : nu1;
    }
}
