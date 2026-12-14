package defpackage;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: uz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8324uz {
    public final StringBuilder a = new StringBuilder();
    public final Object b;
    public int c;
    public final C0734Hb d;
    public final HashMap e;
    public int f;

    public C8324uz(C0734Hb c0734Hb) {
        Object obj = new Object();
        this.b = obj;
        this.e = new HashMap();
        this.c = 1;
        synchronized (obj) {
            this.d = c0734Hb;
            this.f = this.c;
        }
    }

    public final C7788sz a(String str) {
        HashMap map = this.e;
        for (InterfaceC4303fy interfaceC4303fy : map.keySet()) {
            if (str.equals(interfaceC4303fy.a().e())) {
                return (C7788sz) map.get(interfaceC4303fy);
            }
        }
        return null;
    }

    public final void b() {
        boolean zA = AbstractC5045ii3.a(3, "CameraStateRegistry");
        StringBuilder sb = this.a;
        if (zA) {
            sb.setLength(0);
            sb.append("Recalculating open cameras:\n");
            sb.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            sb.append("-------------------------------------------------------------------\n");
        }
        int i = 0;
        for (Map.Entry entry : this.e.entrySet()) {
            if (AbstractC5045ii3.a(3, "CameraStateRegistry")) {
                sb.append(String.format(Locale.US, "%-45s%-22s\n", ((InterfaceC4303fy) entry.getKey()).toString(), ((C7788sz) entry.getValue()).a != null ? ((C7788sz) entry.getValue()).a.toString() : "UNKNOWN"));
            }
            EnumC1553Oy enumC1553Oy = ((C7788sz) entry.getValue()).a;
            if (enumC1553Oy != null && enumC1553Oy.O) {
                i++;
            }
        }
        if (AbstractC5045ii3.a(3, "CameraStateRegistry")) {
            sb.append("-------------------------------------------------------------------\n");
            Locale locale = Locale.US;
            sb.append(AbstractC1329Mu.e(i, this.c, "Open count: ", " (Max allowed: ", ")"));
        }
        this.f = Math.max(this.c - i, 0);
    }

    public final boolean c(InterfaceC4303fy interfaceC4303fy) {
        boolean z;
        synchronized (this.b) {
            try {
                C7788sz c7788sz = (C7788sz) this.e.get(interfaceC4303fy);
                Re3.e(c7788sz, "Camera must first be registered with registerCamera()");
                z = true;
                if (AbstractC5045ii3.a(3, "CameraStateRegistry")) {
                    this.a.setLength(0);
                    StringBuilder sb = this.a;
                    Locale locale = Locale.US;
                    Integer numValueOf = Integer.valueOf(this.f);
                    EnumC1553Oy enumC1553Oy = c7788sz.a;
                    sb.append(String.format(locale, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", interfaceC4303fy, numValueOf, Boolean.valueOf(enumC1553Oy != null && enumC1553Oy.O), c7788sz.a));
                }
                if (this.f > 0) {
                    c7788sz.a = EnumC1553Oy.OPENING;
                } else {
                    EnumC1553Oy enumC1553Oy2 = c7788sz.a;
                    if (enumC1553Oy2 != null && enumC1553Oy2.O) {
                        c7788sz.a = EnumC1553Oy.OPENING;
                    } else {
                        z = false;
                    }
                }
                if (AbstractC5045ii3.a(3, "CameraStateRegistry")) {
                    StringBuilder sb2 = this.a;
                    Locale locale2 = Locale.US;
                    sb2.append(" --> ".concat(z ? "SUCCESS" : "FAIL"));
                    this.a.getClass();
                }
                if (z) {
                    b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean d(String str, String str2) {
        synchronized (this.b) {
            try {
                boolean z = true;
                if (this.d.a != 2) {
                    return true;
                }
                EnumC1553Oy enumC1553Oy = null;
                EnumC1553Oy enumC1553Oy2 = a(str) != null ? a(str).a : null;
                if (str2 != null && a(str2) != null) {
                    enumC1553Oy = a(str2).a;
                }
                EnumC1553Oy enumC1553Oy3 = EnumC1553Oy.OPEN;
                boolean z2 = enumC1553Oy3.equals(enumC1553Oy2) || EnumC1553Oy.CONFIGURED.equals(enumC1553Oy2);
                boolean z3 = enumC1553Oy3.equals(enumC1553Oy) || EnumC1553Oy.CONFIGURED.equals(enumC1553Oy);
                if (!z2 || !z3) {
                    z = false;
                }
                return z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
