package defpackage;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: yZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9283yZ {
    public static final Set m = B52.i("off", "already said full", "already warned this cycle");
    public final Context a;
    public final V70 b;
    public final WU c;
    public final InterfaceC0139Bi0 d;
    public long f;
    public boolean g;
    public C2020Tk2 j;
    public C8747wZ l;
    public final U70 e = new U70(new I(this, 20));
    public int h = -1;
    public final ArrayList i = new ArrayList();
    public final C1945Ss k = new C1945Ss(this, 1);

    public C9283yZ(Context context, V70 v70, WU wu, C11 c11) {
        this.a = context;
        this.b = v70;
        this.c = wu;
        this.d = c11;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void a(C9283yZ c9283yZ, Intent intent) {
        String strJ0;
        c9283yZ.getClass();
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            Context context = c9283yZ.a;
            switch (iHashCode) {
                case -1886648615:
                    if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                        c9283yZ.d(new C8479vZ(D70.V, (String) null, c9283yZ.b(), 10));
                        return;
                    }
                    return;
                case -1676458352:
                    if (action.equals("android.intent.action.HEADSET_PLUG")) {
                        c9283yZ.d(new C8479vZ(intent.getIntExtra("state", -1) == 1 ? D70.b0 : D70.c0, (String) null, c9283yZ.h, 10));
                        return;
                    }
                    return;
                case -1538406691:
                    if (action.equals("android.intent.action.BATTERY_CHANGED")) {
                        int intExtra = intent.getIntExtra("level", -1);
                        int intExtra2 = intent.getIntExtra("scale", -1);
                        if (intExtra < 0 || intExtra2 <= 0) {
                            return;
                        }
                        int i = (intExtra * 100) / intExtra2;
                        int intExtra3 = intent.getIntExtra("status", -1);
                        boolean z = intExtra3 == 2 || intExtra3 == 5;
                        int i2 = c9283yZ.h;
                        c9283yZ.h = i;
                        if (z) {
                            if (intExtra3 == 5 || i >= 100) {
                                c9283yZ.d(new C8479vZ(D70.W, (String) null, i, 10));
                                return;
                            }
                            return;
                        }
                        if (i2 < 0) {
                            return;
                        }
                        if (i2 > 10 && i <= 10) {
                            c9283yZ.d(new C8479vZ(D70.Y, (String) null, i, 10));
                            return;
                        }
                        V70 v70 = c9283yZ.b;
                        if (i2 <= v70.a() || i > v70.a()) {
                            return;
                        }
                        c9283yZ.d(new C8479vZ(D70.X, (String) null, i, 10));
                        return;
                    }
                    return;
                case -1076576821:
                    if (action.equals("android.intent.action.AIRPLANE_MODE")) {
                        c9283yZ.d(new C8479vZ(intent.getBooleanExtra("state", false) ? D70.h0 : D70.i0, (String) null, 0, 14));
                        return;
                    }
                    return;
                case -301431627:
                    if (action.equals("android.bluetooth.device.action.ACL_CONNECTED")) {
                        c9283yZ.d(new C8479vZ(D70.d0, c9283yZ.c(intent), 0, 12));
                        return;
                    }
                    return;
                case 525384130:
                    if (!action.equals("android.intent.action.PACKAGE_REMOVED")) {
                        return;
                    }
                    break;
                case 1019184907:
                    if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                        C0673Gl2 c0673Gl2 = C0673Gl2.a;
                        Context applicationContext = context.getApplicationContext();
                        if (C0673Gl2.d.compareAndSet(false, true)) {
                            AbstractC5030if3.f(C0673Gl2.f, null, 0, new C9611zl2(applicationContext, null), 3);
                        }
                        c9283yZ.d(new C8479vZ(D70.U, (String) null, c9283yZ.b(), 10));
                        return;
                    }
                    return;
                case 1544582882:
                    if (!action.equals("android.intent.action.PACKAGE_ADDED")) {
                        return;
                    }
                    break;
                case 1779291251:
                    if (action.equals("android.os.action.POWER_SAVE_MODE_CHANGED")) {
                        Object systemService = context.getSystemService("power");
                        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                        c9283yZ.d(new C8479vZ(powerManager != null && powerManager.isPowerSaveMode() ? D70.Z : D70.a0, (String) null, 0, 14));
                        return;
                    }
                    return;
                case 1821585647:
                    if (action.equals("android.bluetooth.device.action.ACL_DISCONNECTED")) {
                        c9283yZ.d(new C8479vZ(D70.e0, c9283yZ.c(intent), 0, 12));
                        return;
                    }
                    return;
                case 2070024785:
                    if (action.equals("android.media.RINGER_MODE_CHANGED")) {
                        c9283yZ.d(new C8479vZ(intent.getIntExtra("android.media.EXTRA_RINGER_MODE", 2) == 2 ? D70.k0 : D70.j0, (String) null, 0, 14));
                        return;
                    }
                    return;
                default:
                    return;
            }
            if (intent.getBooleanExtra("android.intent.extra.REPLACING", false)) {
                return;
            }
            try {
                C6102mg.m.H(context).d();
            } catch (Throwable unused) {
            }
            Uri data = intent.getData();
            String schemeSpecificPart = data != null ? data.getSchemeSpecificPart() : null;
            if (schemeSpecificPart == null) {
                schemeSpecificPart = "";
            }
            if (schemeSpecificPart.length() == 0 || schemeSpecificPart.equals(context.getPackageName())) {
                return;
            }
            D70 d70 = AbstractC2894ag3.b(intent.getAction(), "android.intent.action.PACKAGE_ADDED") ? D70.l0 : D70.m0;
            PackageManager packageManager = context.getPackageManager();
            try {
                strJ0 = packageManager.getApplicationInfo(schemeSpecificPart, 0).loadLabel(packageManager).toString();
            } catch (Exception unused2) {
                strJ0 = AbstractC5868ln2.j0(schemeSpecificPart, '.', schemeSpecificPart);
                if (strJ0.length() > 0) {
                    strJ0 = ((Object) String.valueOf(strJ0.charAt(0)).toUpperCase(Locale.ROOT)) + strJ0.substring(1);
                }
            }
            c9283yZ.d(new C8479vZ(d70, strJ0, 0, 12));
        }
    }

    public final int b() {
        int i = this.h;
        if (i >= 0 && i < 101) {
            return i;
        }
        try {
            return ((BatteryManager) this.a.getSystemService("batterymanager")).getIntProperty(4);
        } catch (Exception unused) {
            return -1;
        }
    }

    public final String c(Intent intent) {
        BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
        if (bluetoothDevice == null) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 31 && AbstractC4986iW.d(this.a, "android.permission.BLUETOOTH_CONNECT") != 0) {
            return "";
        }
        try {
            String name = bluetoothDevice.getName();
            return name == null ? "" : name;
        } catch (SecurityException unused) {
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f8  */
    public final void d(C8479vZ c8479vZ) {
        Object s70;
        int iOrdinal;
        D70 d70;
        Long l;
        S70 s71;
        Long l2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f < 3000) {
            return;
        }
        U70 u70 = this.e;
        C8479vZ c8479vZA = C8479vZ.a(c8479vZ, null, jCurrentTimeMillis, 7);
        u70.getClass();
        int[] iArr = T70.a;
        D70 d71 = c8479vZA.a;
        boolean z = true;
        if (iArr[d71.ordinal()] == 1) {
            u70.a = false;
            u70.b = false;
            int i = c8479vZA.c;
            if (95 > i || i >= 101) {
                u70.c = false;
            }
        }
        D70 d72 = D70.U;
        R70 r70 = R70.c;
        InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) u70.d;
        HashMap map = (HashMap) u70.e;
        if (d71 == d72 || d71 == D70.V) {
            if (((D70) u70.f) == d71) {
                s70 = new S70(AbstractC1329Mu.h("already told ", d71.O));
            } else {
                u70.f = d71;
                if (((Boolean) interfaceC0139Bi0.k(d71)).booleanValue()) {
                    map.put(d71, Long.valueOf(jCurrentTimeMillis));
                    s70 = r70;
                } else {
                    s70 = new S70("off");
                }
            }
        } else if (((Boolean) interfaceC0139Bi0.k(d71)).booleanValue()) {
            int iOrdinal2 = d71.ordinal();
            if (iOrdinal2 != 2) {
                if (iOrdinal2 != 3) {
                    if (iOrdinal2 != 4) {
                        iOrdinal = d71.ordinal();
                        if (iOrdinal != 7) {
                            d70 = D70.c0;
                        } else if (iOrdinal != 8) {
                            d70 = null;
                        } else {
                            d70 = D70.b0;
                        }
                        if (d70 != null) {
                            l = (Long) map.get(d71);
                            if (l != null) {
                            }
                            map.put(d71, Long.valueOf(jCurrentTimeMillis));
                            s70 = r70;
                        } else {
                            l = (Long) map.get(d71);
                            if (l != null) {
                            }
                            map.put(d71, Long.valueOf(jCurrentTimeMillis));
                            s70 = r70;
                        }
                        s70 = s71;
                    } else if (u70.b) {
                        s70 = new S70("already warned this cycle");
                    } else {
                        u70.b = true;
                        iOrdinal = d71.ordinal();
                        if (iOrdinal != 7) {
                            d70 = D70.c0;
                        } else if (iOrdinal != 8) {
                            d70 = null;
                        } else {
                            d70 = D70.b0;
                        }
                        if (d70 != null || (l2 = (Long) map.get(d70)) == null || jCurrentTimeMillis - l2.longValue() >= 3000) {
                            l = (Long) map.get(d71);
                            if (l != null || jCurrentTimeMillis - l.longValue() >= 60000) {
                                map.put(d71, Long.valueOf(jCurrentTimeMillis));
                                s70 = r70;
                            } else {
                                s71 = new S70(AbstractC2951au1.f(jCurrentTimeMillis - l.longValue(), "repeat (", "ms ago)"));
                            }
                        } else {
                            s71 = new S70("flapping (" + d70.O + " " + (jCurrentTimeMillis - l2.longValue()) + "ms ago)");
                        }
                        s70 = s71;
                    }
                } else if (u70.a) {
                    s70 = new S70("already warned this cycle");
                } else {
                    u70.a = true;
                    iOrdinal = d71.ordinal();
                    if (iOrdinal != 7) {
                        d70 = D70.c0;
                    } else if (iOrdinal != 8) {
                        d70 = null;
                    } else {
                        d70 = D70.b0;
                    }
                    if (d70 != null) {
                        l = (Long) map.get(d71);
                        if (l != null) {
                        }
                        map.put(d71, Long.valueOf(jCurrentTimeMillis));
                        s70 = r70;
                    } else {
                        l = (Long) map.get(d71);
                        if (l != null) {
                        }
                        map.put(d71, Long.valueOf(jCurrentTimeMillis));
                        s70 = r70;
                    }
                    s70 = s71;
                }
            } else if (u70.c) {
                s70 = new S70("already said full");
            } else {
                u70.c = true;
                iOrdinal = d71.ordinal();
                if (iOrdinal != 7) {
                    d70 = D70.c0;
                } else if (iOrdinal != 8) {
                    d70 = null;
                } else {
                    d70 = D70.b0;
                }
                if (d70 != null) {
                    l = (Long) map.get(d71);
                    if (l != null) {
                    }
                    map.put(d71, Long.valueOf(jCurrentTimeMillis));
                    s70 = r70;
                } else {
                    l = (Long) map.get(d71);
                    if (l != null) {
                    }
                    map.put(d71, Long.valueOf(jCurrentTimeMillis));
                    s70 = r70;
                }
                s70 = s71;
            }
        } else {
            s70 = new S70("off");
        }
        if (s70 instanceof S70) {
            S70 s72 = (S70) s70;
            if (m.contains(s72.c) || AbstractC8011tn2.u(s72.c, "repeat (", false)) {
                return;
            }
            File file = AbstractC3806e6.a;
            AbstractC7896tN0.l("EVENT ", c8479vZ.a.O, " skipped — ", s72.c);
            return;
        }
        if (s70.equals(r70)) {
            File file2 = AbstractC3806e6.a;
            String str = c8479vZ.a.O;
            String str2 = c8479vZ.b;
            int i2 = c8479vZ.c;
            StringBuilder sbN = AbstractC0094Ax.n("EVENT ", str, " announce detail='", str2, "' pct=");
            sbN.append(i2);
            AbstractC3806e6.c(sbN.toString());
            synchronized (this.i) {
                List listE = AbstractC3013b73.e(this.i, C8479vZ.a(c8479vZ, null, jCurrentTimeMillis, 7));
                if (listE.size() >= this.i.size()) {
                    z = false;
                }
                this.i.clear();
                this.i.addAll(listE);
            }
            if (z) {
                AbstractC0094Ax.v("EVENT ", c8479vZ.a.O, " cancels the charger line still waiting: nothing said");
            }
            C2020Tk2 c2020Tk2 = this.j;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            this.j = AbstractC5030if3.f(this.c, null, 0, new C9015xZ(this, null), 3);
        }
    }

    public final void e() {
        if (this.g) {
            try {
                this.a.unregisterReceiver(this.k);
            } catch (Throwable unused) {
            }
            C8747wZ c8747wZ = this.l;
            if (c8747wZ != null) {
                try {
                    ((ConnectivityManager) this.a.getSystemService("connectivity")).unregisterNetworkCallback(c8747wZ);
                } catch (Throwable unused2) {
                }
            }
            this.l = null;
            C2020Tk2 c2020Tk2 = this.j;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            this.j = null;
            synchronized (this.i) {
                this.i.clear();
            }
            this.g = false;
        }
    }
}
