package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.media.AudioManager;
import android.provider.CallLog;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: Gl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0673Gl2 {
    public static volatile C2432Xj2 b;
    public static volatile C3211bs1 e;
    public static final C0673Gl2 a = new C0673Gl2();
    public static final ConcurrentHashMap c = new ConcurrentHashMap();
    public static final AtomicBoolean d = new AtomicBoolean(false);
    public static final C3639dU f = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public static final LinkedHashMap g = new LinkedHashMap();
    public static final C0772Hk1 h = AbstractC9162y53.a();

    /* JADX WARN: Code duplicated, block: B:42:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:43:0x0102  */
    /* JADX WARN: Code duplicated, block: B:47:0x0110 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:49:0x0112 A[Catch: all -> 0x0183, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:45:0x0108, B:49:0x0112), top: B:74:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final Object a(Context context, String str, long j, int i, InterfaceC4174fU interfaceC4174fU) {
        C8539vl2 c8539vl2;
        C2432Xj2 c2432Xj2;
        String str2;
        String str3;
        int i2;
        long j2;
        String str4;
        String str5;
        String str6;
        LinkedHashMap linkedHashMap;
        VX vxC;
        C0673Gl2 c0673Gl2 = a;
        if (interfaceC4174fU instanceof C8539vl2) {
            c8539vl2 = (C8539vl2) interfaceC4174fU;
            int i3 = c8539vl2.Z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8539vl2.Z = i3 - Integer.MIN_VALUE;
            } else {
                c8539vl2 = new C8539vl2(interfaceC4174fU);
            }
        } else {
            c8539vl2 = new C8539vl2(interfaceC4174fU);
        }
        Object objQ = c8539vl2.Y;
        XU xu = XU.O;
        int i4 = c8539vl2.Z;
        if (i4 != 0) {
            if (i4 == 1) {
                str5 = (String) c8539vl2.R;
                Gg3.i(objQ);
                File file = AbstractC3806e6.a;
                AbstractC0094Ax.v("TTS cached (", str5, ") — spoke in her own voice");
                return Boolean.TRUE;
            }
            if (i4 == 2) {
                i2 = c8539vl2.X;
                j2 = c8539vl2.W;
                String str7 = c8539vl2.V;
                String str8 = c8539vl2.U;
                C2432Xj2 c2432Xj3 = c8539vl2.T;
                str3 = c8539vl2.S;
                C0673Gl2 c0673Gl3 = (C0673Gl2) c8539vl2.R;
                Gg3.i(objQ);
                str2 = str7;
                str4 = str8;
                c2432Xj2 = c2432Xj3;
                c0673Gl2 = c0673Gl3;
                str6 = (String) objQ;
                if (str6.length() == 0) {
                    return Boolean.FALSE;
                }
                c0673Gl2.getClass();
                linkedHashMap = g;
                synchronized (linkedHashMap) {
                    vxC = (VX) linkedHashMap.get(str3);
                    if (vxC != null) {
                        vxC = AbstractC5030if3.c(f, null, new C9075xl2(str4, str6, str2, str3, c2432Xj2, null), 3);
                        linkedHashMap.put(str3, vxC);
                    }
                }
                C8807wl2 c8807wl2 = new C8807wl2(vxC, null);
                c8539vl2.R = c0673Gl2;
                c8539vl2.S = null;
                c8539vl2.T = null;
                c8539vl2.U = null;
                c8539vl2.V = null;
                c8539vl2.W = j2;
                c8539vl2.X = i2;
                c8539vl2.Z = 3;
                objQ = AbstractC6885pb3.q(j2, c8807wl2, c8539vl2);
                if (objQ == xu) {
                    return xu;
                }
            } else if (i4 == 3) {
                i2 = c8539vl2.X;
                j2 = c8539vl2.W;
                c0673Gl2 = (C0673Gl2) c8539vl2.R;
                Gg3.i(objQ);
            } else {
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objQ);
            }
            return Boolean.TRUE;
        }
        Gg3.i(objQ);
        if (AbstractC8011tn2.o(str)) {
            return Boolean.FALSE;
        }
        C2432Xj2 c2432Xj4 = b;
        if (c2432Xj4 == null) {
            c2432Xj4 = new C2432Xj2(context.getApplicationContext());
            b = c2432Xj4;
        }
        S72.g.d(context);
        C3447ck2 c3447ck2A = c2432Xj4.a(str, "gemini-tts", "Kore");
        if (c3447ck2A != null) {
            c8539vl2.R = "gemini-tts";
            c8539vl2.Z = 1;
            if (AbstractC5030if3.h(AbstractC5651l00.b, new C9343yl2(c3447ck2A, i, null, null), c8539vl2) == xu) {
                return xu;
            }
            str5 = "gemini-tts";
            File file2 = AbstractC3806e6.a;
            AbstractC0094Ax.v("TTS cached (", str5, ") — spoke in her own voice");
            return Boolean.TRUE;
        }
        if (e("gemini-tts")) {
            return Boolean.FALSE;
        }
        c8539vl2.R = c0673Gl2;
        c8539vl2.S = str;
        c8539vl2.T = c2432Xj4;
        c8539vl2.U = "gemini-tts";
        c8539vl2.V = "Kore";
        c8539vl2.W = j;
        c8539vl2.X = i;
        c8539vl2.Z = 2;
        Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C4790hl2(context, null), c8539vl2);
        if (objH == xu) {
            return xu;
        }
        c2432Xj2 = c2432Xj4;
        str2 = "Kore";
        objQ = objH;
        str3 = str;
        i2 = i;
        j2 = j;
        str4 = "gemini-tts";
        str6 = (String) objQ;
        if (str6.length() == 0) {
            return Boolean.FALSE;
        }
        c0673Gl2.getClass();
        linkedHashMap = g;
        synchronized (linkedHashMap) {
            vxC = (VX) linkedHashMap.get(str3);
            if (vxC != null) {
                vxC = AbstractC5030if3.c(f, null, new C9075xl2(str4, str6, str2, str3, c2432Xj2, null), 3);
                linkedHashMap.put(str3, vxC);
            }
            C8807wl2 c8807wl3 = new C8807wl2(vxC, null);
            c8539vl2.R = c0673Gl2;
            c8539vl2.S = null;
            c8539vl2.T = null;
            c8539vl2.U = null;
            c8539vl2.V = null;
            c8539vl2.W = j2;
            c8539vl2.X = i2;
            c8539vl2.Z = 3;
            objQ = AbstractC6885pb3.q(j2, c8807wl3, c8539vl2);
            if (objQ == xu) {
                return xu;
            }
        }
        AbstractC4250fk2 abstractC4250fk2 = (AbstractC4250fk2) objQ;
        if (abstractC4250fk2 instanceof C3447ck2) {
            c8539vl2.R = null;
            c8539vl2.Z = 4;
            c0673Gl2.getClass();
            if (AbstractC5030if3.h(AbstractC5651l00.b, new C9343yl2((C3447ck2) abstractC4250fk2, i2, null, null), c8539vl2) == xu) {
                return xu;
            }
            return Boolean.TRUE;
        }
        if (abstractC4250fk2 instanceof C3715dk2 ? true : abstractC4250fk2 instanceof C3982ek2) {
            return Boolean.FALSE;
        }
        if (abstractC4250fk2 != null) {
            throw new C6288nN();
        }
        File file3 = AbstractC3806e6.a;
        AbstractC0094Ax.t(j2, "TTS still working at ", "ms — not spoken here (an event line falls back to the device voice); the answer will be cached for next time");
        return Boolean.FALSE;
    }

    public static final List b(Context context) {
        Object nu1;
        Q50 q50 = Q50.O;
        try {
            if (context.checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                return q50;
            }
            ArrayList arrayList = new ArrayList();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Cursor cursorQuery = context.getContentResolver().query(CallLog.Calls.CONTENT_URI, new String[]{"number", "type", "date"}, "date >= ?", new String[]{String.valueOf(jCurrentTimeMillis - 5184000000L)}, "date DESC");
            if (cursorQuery != null) {
                while (arrayList.size() < 2000 && cursorQuery.moveToNext()) {
                    try {
                        String string = cursorQuery.getString(0);
                        if (string != null) {
                            arrayList.add(new C8164uN0(cursorQuery.getLong(2), cursorQuery.getInt(1), string));
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC8254uh3.a(cursorQuery, th);
                            throw th2;
                        }
                    }
                }
                AbstractC8254uh3.a(cursorQuery, null);
            }
            ArrayList arrayListA = C8432vN0.a(jCurrentTimeMillis, arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayListA.iterator();
            while (it.hasNext()) {
                String strJ = AbstractC6652oi3.j(context, (String) it.next());
                if (strJ != null) {
                    arrayList2.add(strJ);
                }
            }
            nu1 = AbstractC6552oM.C(arrayList2);
            Object obj = q50;
            if (!(nu1 instanceof NU1)) {
                obj = nu1;
            }
            return (List) obj;
        } catch (Throwable th3) {
            nu1 = new NU1(th3);
        }
    }

    public static final boolean c(Context context) {
        Object nu1;
        try {
            boolean zA = Je3.l(context).a();
            AudioManager audioManager = (AudioManager) context.getSystemService(AudioManager.class);
            boolean z = false;
            int mode = audioManager != null ? audioManager.getMode() : 0;
            if (zA && i() && mode == 0) {
                z = true;
            }
            nu1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public static final boolean d() {
        Object nu1;
        try {
            nu1 = Boolean.valueOf(MayaForegroundService.i6.O.getValue() == EnumC5004ia1.R);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public static boolean e(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = (Long) c.get(str);
        if (l == null) {
            l = 0L;
        }
        return jCurrentTimeMillis < l.longValue();
    }

    public static boolean i() {
        Object nu1;
        try {
            EnumC5004ia1 enumC5004ia1 = (EnumC5004ia1) MayaForegroundService.i6.O.getValue();
            nu1 = Boolean.valueOf(enumC5004ia1 == EnumC5004ia1.O || enumC5004ia1 == EnumC5004ia1.S);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.TRUE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public static Object j(Context context, C5592kl2 c5592kl2, long j, InterfaceC4174fU interfaceC4174fU) {
        if (AbstractC8011tn2.o(c5592kl2.a)) {
            return Boolean.FALSE;
        }
        Context applicationContext = context.getApplicationContext();
        C0465El2 c0465El2 = new C0465El2(new C5597kn(i(), false), 0);
        return C7191qj1.e0.P(c5592kl2, j, new C0153Bl2(applicationContext, c0465El2, null, 0), c0465El2, new C0257Cl2(1, c0465El2, null), new C0361Dl2(context, 1, null), C5324jl2.W, C0653Gg2.j0, interfaceC4174fU);
    }

    public final C3211bs1 f(Context context) {
        C3211bs1 c3211bs1 = e;
        if (c3211bs1 == null) {
            synchronized (this) {
                c3211bs1 = e;
                if (c3211bs1 == null) {
                    C7551s50 c7551s50 = new C7551s50(context, 2);
                    C7345rJ1 c7345rJ1 = C7345rJ1.a;
                    c3211bs1 = new C3211bs1(c7551s50, new DU1(new File(context.getApplicationContext().getFilesDir(), "standby_respelt.json")), new C7194qk0(context), new C6762p8(context, 6), new C6995q1(context, 3), f);
                    e = c3211bs1;
                }
            }
        }
        return c3211bs1;
    }

    public final boolean g(Context context) {
        try {
            return f(context.getApplicationContext()).a.c() instanceof C2147Uq1;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:55:0x0106  */
    /* JADX WARN: Code duplicated, block: B:57:0x010a  */
    /* JADX WARN: Code duplicated, block: B:61:0x011e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0127  */
    /* JADX WARN: Code duplicated, block: B:64:0x0148 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x015d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x015e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0160  */
    /* JADX WARN: Code duplicated, block: B:71:0x0166  */
    /* JADX WARN: Code duplicated, block: B:74:0x0186 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x0187  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c3 A[LOOP:0: B:50:0x00ef->B:85:0x01c3, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x0187 -> B:76:0x018d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object h(android.content.Context r18, java.util.List r19, defpackage.InterfaceC4174fU r20) {
        /*
            Method dump skipped, instruction units count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0673Gl2.h(android.content.Context, java.util.List, fU):java.lang.Object");
    }
}
