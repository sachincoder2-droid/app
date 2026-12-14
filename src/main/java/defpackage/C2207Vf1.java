package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* JADX INFO: renamed from: Vf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2207Vf1 {
    public final RA0 a;
    public final C6856pV b;
    public final HashMap c;

    public C2207Vf1(Context context, C6856pV c6856pV) {
        RA0 ra0 = new RA0(context);
        this.c = new HashMap();
        this.a = ra0;
        this.b = c6856pV;
    }

    public final synchronized VE2 a(String str) {
        if (this.c.containsKey(str)) {
            return (VE2) this.c.get(str);
        }
        CctBackendFactory cctBackendFactoryM = this.a.m(str);
        if (cctBackendFactoryM == null) {
            return null;
        }
        C6856pV c6856pV = this.b;
        VE2 ve2Create = cctBackendFactoryM.create(new C0462El(c6856pV.a, c6856pV.b, c6856pV.c, str));
        this.c.put(str, ve2Create);
        return ve2Create;
    }
}
