package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import com.getmaya.android.telemetry.OpsUploader;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: sx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7781sx0 implements OU, InterfaceC4446gV {
    public static C7781sx0 O;

    public static final void b(C6718oz0 c6718oz0) {
        C2544Yl2 c2544Yl2;
        NB1 nb1;
        MB1 mb1;
        C2544Yl2 c2544Yl3 = HO1.v;
        do {
            c2544Yl2 = HO1.v;
            nb1 = (NB1) c2544Yl2.getValue();
            mb1 = (MB1) nb1;
            BB1 bb1B = mb1.Q;
            ZN0 zn0 = (ZN0) bb1B.get(c6718oz0);
            if (zn0 != null) {
                int iHashCode = c6718oz0 != null ? c6718oz0.hashCode() : 0;
                C6795pF2 c6795pF2 = bb1B.O;
                C6795pF2 c6795pF2V = c6795pF2.v(c6718oz0, iHashCode, 0);
                if (c6795pF2 != c6795pF2V) {
                    bb1B = c6795pF2V == null ? BB1.Q : new BB1(c6795pF2V, bb1B.P - 1);
                }
                Ki3 ki3 = Ki3.T;
                Object obj = zn0.a;
                boolean z = obj != ki3;
                Object obj2 = zn0.b;
                if (z) {
                    bb1B = bb1B.b(obj, new ZN0(((ZN0) bb1B.get(obj)).a, obj2));
                }
                if (obj2 != ki3) {
                    bb1B = bb1B.b(obj2, new ZN0(obj, ((ZN0) bb1B.get(obj2)).b));
                }
                Object obj3 = obj != ki3 ? mb1.O : obj2;
                if (obj2 != ki3) {
                    obj = mb1.P;
                }
                mb1 = new MB1(obj3, obj, bb1B);
            }
            if (nb1 == mb1) {
                return;
            }
        } while (!c2544Yl2.h(nb1, mb1));
    }

    public static boolean c(Context context) {
        if (AbstractC7291r63.d("V+VWCrcycZx+px+0KJfraVrjQxOoaTzAP7gC9imM4A==").length() == 0) {
            return false;
        }
        return C8097u70.d.q(context).a();
    }

    public static EnumC8689wK1 g(String str) {
        Object next;
        C5954m70 c5954m70 = EnumC8689wK1.U;
        C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
        while (true) {
            if (!c2974b0K.hasNext()) {
                next = null;
                break;
            }
            next = c2974b0K.next();
            EnumC8689wK1 enumC8689wK1 = (EnumC8689wK1) next;
            if (enumC8689wK1.O.length() > 0 && AbstractC2894ag3.b(enumC8689wK1.O, str)) {
                break;
            }
        }
        EnumC8689wK1 enumC8689wK2 = (EnumC8689wK1) next;
        return enumC8689wK2 == null ? EnumC8689wK1.UNKNOWN : enumC8689wK2;
    }

    public static void i(Context context) {
        if (AbstractC7291r63.d("V+VWCrcycZx+px+0KJfraVrjQxOoaTzAP7gC9imM4A==").length() == 0) {
            return;
        }
        C0600Ft1 c0600Ft1 = new C0600Ft1(OpsUploader.class, 4L, TimeUnit.HOURS);
        ((C9006xW2) c0600Ft1.b).j = new C5504kS(2, false, false, true, false, -1L, -1L, AbstractC6552oM.t0(new LinkedHashSet()));
        try {
            C5791lW2.n(context).m("maya_ops_upload", (C6242nB1) c0600Ft1.b());
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r12[r13] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        if (r12[r13] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008e, code lost:
    
        if (r12[r13] <= (-65)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int k(int r11, byte[] r12, int r13, int r14) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7781sx0.k(int, byte[], int, int):int");
    }

    @Override // defpackage.InterfaceC4446gV
    public Object a(C4178fV c4178fV) {
        return C5395k22.e0.k(c4178fV);
    }

    public EH0 d(Context context) {
        EH0 eh0 = EH0.j;
        if (eh0 == null) {
            synchronized (this) {
                eh0 = EH0.j;
                if (eh0 == null) {
                    eh0 = new EH0(context.getApplicationContext());
                    EH0.j = eh0;
                }
            }
        }
        return eh0;
    }

    public C2203Ve1 e(Context context) {
        C2203Ve1 c2203Ve1 = C2203Ve1.p;
        if (c2203Ve1 == null) {
            synchronized (this) {
                c2203Ve1 = C2203Ve1.p;
                if (c2203Ve1 == null) {
                    c2203Ve1 = new C2203Ve1(context.getApplicationContext());
                    C2203Ve1.p = c2203Ve1;
                }
            }
        }
        return c2203Ve1;
    }

    public C4724hX1 f(Context context) {
        C4724hX1 c4724hX1 = C4724hX1.f;
        if (c4724hX1 == null) {
            synchronized (this) {
                c4724hX1 = C4724hX1.f;
                if (c4724hX1 == null) {
                    c4724hX1 = new C4724hX1(context.getApplicationContext());
                    C4724hX1.f = c4724hX1;
                }
            }
        }
        return c4724hX1;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x017e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0180 A[Catch: Exception -> 0x0187, TRY_LEAVE, TryCatch #14 {Exception -> 0x0187, blocks: (B:102:0x0176, B:105:0x0180), top: B:228:0x0176 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:122:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:133:0x0281  */
    /* JADX WARN: Code duplicated, block: B:136:0x028c  */
    /* JADX WARN: Code duplicated, block: B:139:0x02af  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:145:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:148:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:165:0x03be  */
    /* JADX WARN: Code duplicated, block: B:171:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:173:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:219:0x0381 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:58:0x0104  */
    /* JADX WARN: Code duplicated, block: B:59:0x0106  */
    /* JADX WARN: Code duplicated, block: B:62:0x010b  */
    /* JADX WARN: Code duplicated, block: B:63:0x010d  */
    /* JADX WARN: Code duplicated, block: B:67:0x011a A[Catch: Exception -> 0x0130, TryCatch #1 {Exception -> 0x0130, blocks: (B:65:0x0110, B:67:0x011a, B:70:0x0120), top: B:204:0x0110 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x011d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0120 A[Catch: Exception -> 0x0130, TRY_LEAVE, TryCatch #1 {Exception -> 0x0130, blocks: (B:65:0x0110, B:67:0x011a, B:70:0x0120), top: B:204:0x0110 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x012d  */
    /* JADX WARN: Code duplicated, block: B:78:0x013e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX WARN: Code duplicated, block: B:82:0x0145 A[Catch: Exception -> 0x014c, TryCatch #5 {Exception -> 0x014c, blocks: (B:76:0x0132, B:82:0x0145, B:83:0x0148), top: B:212:0x0132 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0148 A[Catch: Exception -> 0x014c, TRY_LEAVE, TryCatch #5 {Exception -> 0x014c, blocks: (B:76:0x0132, B:82:0x0145, B:83:0x0148), top: B:212:0x0132 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0159  */
    /* JADX WARN: Code duplicated, block: B:90:0x015c  */
    /* JADX WARN: Code duplicated, block: B:92:0x015f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0162  */
    /* JADX WARN: Code duplicated, block: B:95:0x0165 A[Catch: Exception -> 0x0175, TryCatch #7 {Exception -> 0x0175, blocks: (B:86:0x014d, B:95:0x0165, B:96:0x016a), top: B:215:0x014d }] */
    /* JADX WARN: Code duplicated, block: B:97:0x016b  */
    /* JADX WARN: Code duplicated, block: B:98:0x016e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0171  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public Object h(Context context, List list, InterfaceC4174fU interfaceC4174fU) {
        C5095iv1 c5095iv1;
        String strV0;
        List list2;
        C7781sx0 c7781sx0;
        Context context2;
        String str;
        C7781sx0 c7781sx1;
        S72 s72;
        List list3;
        Context context3;
        C4205fb1 c4205fb1;
        Object nu1;
        Context context4;
        Object c3757dv1;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Object obj;
        Object obj2;
        String str7;
        String str8;
        Object nu2;
        Object c4025ev1;
        Object nu3;
        Object obj3;
        Object nu4;
        Object obj4;
        Object obj5;
        Object obj6;
        Charset charset;
        GZIPOutputStream gZIPOutputStream;
        byte[] byteArray;
        String strValueOf;
        String strD;
        Object nu5;
        Object obj7;
        String str9;
        int i;
        int i2;
        String str10;
        GU1 gu1F;
        String string;
        String strH;
        int iOrdinal;
        String str11;
        int iOrdinal2;
        Boolean bool;
        Object systemService;
        PowerManager powerManager;
        Boolean boolValueOf;
        String string2;
        if (interfaceC4174fU instanceof C5095iv1) {
            c5095iv1 = (C5095iv1) interfaceC4174fU;
            int i3 = c5095iv1.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5095iv1.Y = i3 - Integer.MIN_VALUE;
            } else {
                c5095iv1 = new C5095iv1(this, interfaceC4174fU);
            }
        } else {
            c5095iv1 = new C5095iv1(this, interfaceC4174fU);
        }
        Object obj8 = c5095iv1.W;
        XU xu = XU.O;
        int i4 = c5095iv1.Y;
        String str12 = "";
        if (i4 == 0) {
            Gg3.i(obj8);
            strV0 = AbstractC5868ln2.v0(AbstractC7291r63.d("V+VWCrcycZx+px+0KJfraVrjQxOoaTzAP7gC9imM4A=="), '/');
            if (strV0.length() == 0) {
                return new Integer(0);
            }
            S72 s72D = S72.g.d(context);
            try {
                c5095iv1.R = this;
                c5095iv1.S = context;
                list2 = list;
                try {
                    c5095iv1.T = list2;
                    c5095iv1.U = strV0;
                    c5095iv1.V = s72D;
                    c5095iv1.Y = 1;
                    Object objD = AbstractC7301r83.d(s72D.f, c5095iv1);
                    if (objD == xu) {
                        return xu;
                    }
                    c7781sx1 = this;
                    s72 = s72D;
                    obj8 = objD;
                    context2 = context;
                } catch (Throwable th) {
                    th = th;
                    c7781sx0 = this;
                    context2 = context;
                    str = strV0;
                    nu1 = new NU1(th);
                    context4 = context2;
                }
            } catch (Throwable th2) {
                th = th2;
                list2 = list;
            }
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c4205fb1 = (C4205fb1) c5095iv1.V;
                str = c5095iv1.U;
                list3 = c5095iv1.T;
                context3 = c5095iv1.S;
                c7781sx0 = c5095iv1.R;
                try {
                    Gg3.i(obj8);
                    nu1 = new C3757dv1((String) obj8, "", c4205fb1.h, c4205fb1.i);
                    context4 = context3;
                    list2 = list3;
                } catch (Throwable th3) {
                    th = th3;
                    context2 = context3;
                    list2 = list3;
                    nu1 = new NU1(th);
                    context4 = context2;
                }
                c3757dv1 = new C3757dv1("", "", "", "");
                if (nu1 instanceof NU1) {
                    nu1 = c3757dv1;
                }
                C3757dv1 c3757dv2 = (C3757dv1) nu1;
                try {
                    string2 = Settings.Secure.getString(context4.getContentResolver(), "android_id");
                    if (string2 == null) {
                        string2 = "unknown";
                    }
                    str2 = string2;
                } catch (Exception unused) {
                    str2 = "unknown";
                }
                str3 = Build.MODEL;
                if (str3 == null) {
                    str4 = "";
                } else {
                    str4 = str3;
                }
                str5 = Build.MANUFACTURER;
                if (str5 == null) {
                    str6 = "";
                } else {
                    str6 = str5;
                }
                int i5 = Build.VERSION.SDK_INT;
                try {
                    systemService = context4.getSystemService("power");
                    if (systemService instanceof PowerManager) {
                        powerManager = (PowerManager) systemService;
                    } else {
                        powerManager = null;
                    }
                    if (powerManager != null) {
                        boolValueOf = Boolean.valueOf(powerManager.isIgnoringBatteryOptimizations(context4.getPackageName()));
                    } else {
                        boolValueOf = null;
                    }
                    obj = boolValueOf;
                } catch (Exception unused2) {
                    obj = null;
                }
                try {
                    C3775e c3775e = C3775e.a;
                    iOrdinal2 = C3775e.l(context4).ordinal();
                    if (iOrdinal2 != 0) {
                        bool = Boolean.TRUE;
                    } else if (iOrdinal2 != 2 || iOrdinal2 == 3) {
                        bool = Boolean.FALSE;
                    } else {
                        bool = null;
                    }
                    obj2 = bool;
                } catch (Exception unused3) {
                    obj2 = null;
                }
                try {
                    C3775e c3775e2 = C3775e.a;
                    iOrdinal = C3775e.l(context4).ordinal();
                    if (iOrdinal != 0) {
                        str11 = "ready";
                    } else if (iOrdinal != 1) {
                        str11 = "rebinding";
                    } else if (iOrdinal != 2) {
                        str11 = "stopped";
                    } else {
                        if (iOrdinal == 3) {
                            throw new C6288nN();
                        }
                        str11 = "off";
                    }
                    str7 = str11;
                } catch (Exception unused4) {
                    str7 = "";
                }
                try {
                    C3775e c3775e3 = C3775e.a;
                    if (C3775e.d(context4)) {
                        strH = AbstractC8646w93.h();
                    } else {
                        strH = "";
                    }
                    str8 = strH;
                } catch (Exception unused5) {
                    str8 = "";
                }
                try {
                    nu2 = AbstractC6235n93.d(context4);
                } catch (Throwable th4) {
                    nu2 = new NU1(th4);
                }
                c4025ev1 = new C4025ev1(null, null, null, "", "", "", "");
                if (nu2 instanceof NU1) {
                    nu2 = c4025ev1;
                }
                C4025ev1 c4025ev2 = (C4025ev1) nu2;
                try {
                    nu3 = AbstractC6384ni3.e(context4);
                } catch (Throwable th5) {
                    nu3 = new NU1(th5);
                }
                if (nu3 instanceof NU1) {
                    nu3 = null;
                }
                obj3 = (Double) nu3;
                try {
                    nu4 = Boolean.valueOf(AbstractC6384ni3.d(context4));
                } catch (Throwable th6) {
                    nu4 = new NU1(th6);
                }
                if (nu4 instanceof NU1) {
                    nu4 = null;
                }
                obj4 = (Boolean) nu4;
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str13 = str;
                StringBuilder sb = new StringBuilder(1024);
                sb.append("{\"device_id\":");
                sb.append(Y83.i(str2));
                sb.append(",\"sent_at\":");
                sb.append(Y83.j(jCurrentTimeMillis));
                sb.append(",\"app\":{\"version\":");
                sb.append(Y83.i("5.2.73"));
                sb.append(",\"code\":262},\"identity\":{\"license_key\":");
                sb.append(Y83.i(c3757dv2.a));
                sb.append(",\"email\":");
                sb.append(Y83.i(""));
                sb.append(",\"user_name\":");
                sb.append(Y83.i(c3757dv2.b));
                sb.append(",\"phone\":");
                sb.append(Y83.i(c3757dv2.c));
                sb.append("},\"profile\":{\"model\":");
                sb.append(Y83.i(str4));
                sb.append(",\"oem\":");
                sb.append(Y83.i(str6));
                sb.append(",\"android\":");
                sb.append(i5);
                sb.append(",\"battery_exempt\":");
                if (obj == null) {
                    obj = "null";
                }
                sb.append(obj);
                sb.append(",\"a11y_bound\":");
                if (obj2 == null) {
                    obj2 = "null";
                }
                sb.append(obj2);
                sb.append(",\"a11y_state\":");
                sb.append(Y83.i(str7));
                sb.append(",\"autostart_mgr\":");
                sb.append(Y83.i(str8));
                sb.append(",\"ram_gb\":");
                if (obj3 == null) {
                    obj3 = "null";
                }
                sb.append(obj3);
                sb.append(",\"lite_mode\":");
                if (obj4 == null) {
                    obj4 = "null";
                }
                sb.append(obj4);
                sb.append(",\"lat\":");
                obj5 = c4025ev2.a;
                if (obj5 == null) {
                    obj5 = "null";
                }
                sb.append(obj5);
                sb.append(",\"lon\":");
                obj6 = c4025ev2.b;
                if (obj6 == null) {
                    obj6 = "null";
                }
                sb.append(obj6);
                sb.append(",\"fix_age_sec\":");
                Long l = c4025ev2.c;
                sb.append(l != null ? l : "null");
                sb.append(",\"area\":");
                sb.append(Y83.i(c4025ev2.d));
                sb.append(",\"country\":");
                sb.append(Y83.i(c4025ev2.e));
                sb.append(",\"carrier\":");
                sb.append(Y83.i(c4025ev2.f));
                sb.append(",\"net_type\":");
                sb.append(Y83.i(c4025ev2.g));
                sb.append("},\"events\":[]}");
                String strK = AbstractC7055qD2.k(AbstractC5868ln2.Z(sb.toString(), "[]}"), "[", AbstractC6552oM.Q(list2, ",", null, null, null, 62), "]}");
                charset = SD.a;
                byte[] bytes = strK.getBytes(charset);
                c7781sx0.getClass();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bytes.length / 3);
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(bytes);
                    AbstractC8254uh3.a(gZIPOutputStream, null);
                    byteArray = byteArrayOutputStream.toByteArray();
                    strValueOf = String.valueOf(System.currentTimeMillis() / 1000.0d);
                    strD = AbstractC7291r63.d("D6YXT/cwPYEgsV7+ede3Lgj1R0zwPTrXIbMIr3jSvCxd9BFM9G5tgyfmWa8hg7YoDfcWTqFua9Ep5g2odoOwKw==");
                    str9 = str12;
                    if (strD.length() != 0) {
                        try {
                            Mac mac = Mac.getInstance("HmacSHA256");
                            mac.init(new SecretKeySpec(strD.getBytes(charset), "HmacSHA256"));
                            mac.update(strValueOf.getBytes(charset));
                            mac.update((byte) 46);
                            mac.update(byteArray);
                            nu5 = AbstractC0450Ei.D(mac.doFinal(), "", null, null, C2683Zu1.S, 30);
                        } catch (Throwable th7) {
                            nu5 = new NU1(th7);
                        }
                        obj7 = str12;
                        if (!(nu5 instanceof NU1)) {
                            obj7 = nu5;
                        }
                        str9 = (String) obj7;
                    }
                    try {
                        KT1 kt1 = new KT1();
                        kt1.f(str13 + "/api/v1/ingest");
                        try {
                            string = Settings.Secure.getString(context4.getContentResolver(), "android_id");
                            if (string == null) {
                                str10 = "unknown";
                            } else {
                                str10 = string;
                            }
                        } catch (Exception unused6) {
                        }
                        kt1.c.g("X-Ops-Device", str10);
                        kt1.c.g("X-Ops-Ts", strValueOf);
                        kt1.c.g("X-Ops-Sig", str9);
                        kt1.c.g("Content-Encoding", "gzip");
                        C0432Ed1 c0432Ed1 = OpsUploader.X;
                        int length = byteArray.length;
                        i = 0;
                        try {
                            AbstractC5471kJ2.c(byteArray.length, 0, length);
                            kt1.d("POST", new NT1(c0432Ed1, length, byteArray, 0));
                            gu1F = C4516gk0.b.b(kt1.a()).f();
                            try {
                                int i6 = gu1F.R;
                                AbstractC8254uh3.a(gu1F, null);
                                i2 = i6;
                            } catch (Throwable th8) {
                                try {
                                    throw th8;
                                } catch (Throwable th9) {
                                    AbstractC8254uh3.a(gu1F, th8);
                                    throw th9;
                                }
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            OpsUploader.W = AbstractC6761p73.c(th);
                            i2 = i;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        i = 0;
                    }
                    return new Integer(i2);
                } catch (Throwable th12) {
                    try {
                        throw th12;
                    } catch (Throwable th13) {
                        AbstractC8254uh3.a(gZIPOutputStream, th12);
                        throw th13;
                    }
                }
            }
            s72 = (S72) c5095iv1.V;
            strV0 = c5095iv1.U;
            list2 = c5095iv1.T;
            context2 = c5095iv1.S;
            c7781sx1 = c5095iv1.R;
            try {
                Gg3.i(obj8);
            } catch (Throwable th14) {
                th = th14;
                str = strV0;
                c7781sx0 = c7781sx1;
                nu1 = new NU1(th);
                context4 = context2;
            }
        }
        C4205fb1 c4205fb2 = (C4205fb1) obj8;
        c5095iv1.R = c7781sx1;
        c5095iv1.S = context2;
        c5095iv1.T = list2;
        c5095iv1.U = strV0;
        c5095iv1.V = c4205fb2;
        c5095iv1.Y = 2;
        Object objJ = s72.j(c5095iv1);
        if (objJ == xu) {
            return xu;
        }
        str = strV0;
        list3 = list2;
        context3 = context2;
        c7781sx0 = c7781sx1;
        c4205fb1 = c4205fb2;
        obj8 = objJ;
        nu1 = new C3757dv1((String) obj8, "", c4205fb1.h, c4205fb1.i);
        context4 = context3;
        list2 = list3;
        c3757dv1 = new C3757dv1("", "", "", "");
        if (nu1 instanceof NU1) {
            nu1 = c3757dv1;
        }
        C3757dv1 c3757dv3 = (C3757dv1) nu1;
        string2 = Settings.Secure.getString(context4.getContentResolver(), "android_id");
        if (string2 == null) {
            string2 = "unknown";
        }
        str2 = string2;
        str3 = Build.MODEL;
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        str5 = Build.MANUFACTURER;
        if (str5 == null) {
            str6 = "";
        } else {
            str6 = str5;
        }
        int i7 = Build.VERSION.SDK_INT;
        systemService = context4.getSystemService("power");
        if (systemService instanceof PowerManager) {
            powerManager = (PowerManager) systemService;
        } else {
            powerManager = null;
        }
        if (powerManager != null) {
            boolValueOf = Boolean.valueOf(powerManager.isIgnoringBatteryOptimizations(context4.getPackageName()));
        } else {
            boolValueOf = null;
        }
        obj = boolValueOf;
        C3775e c3775e4 = C3775e.a;
        iOrdinal2 = C3775e.l(context4).ordinal();
        if (iOrdinal2 != 0) {
            bool = Boolean.TRUE;
        } else if (iOrdinal2 != 2) {
            bool = Boolean.FALSE;
        } else {
            bool = Boolean.FALSE;
        }
        obj2 = bool;
        C3775e c3775e5 = C3775e.a;
        iOrdinal = C3775e.l(context4).ordinal();
        if (iOrdinal != 0) {
            str11 = "ready";
        } else if (iOrdinal != 1) {
            str11 = "rebinding";
        } else if (iOrdinal != 2) {
            str11 = "stopped";
        } else {
            if (iOrdinal == 3) {
                throw new C6288nN();
            }
            str11 = "off";
        }
        str7 = str11;
        C3775e c3775e6 = C3775e.a;
        if (C3775e.d(context4)) {
            strH = "";
        } else {
            strH = AbstractC8646w93.h();
        }
        str8 = strH;
        nu2 = AbstractC6235n93.d(context4);
        c4025ev1 = new C4025ev1(null, null, null, "", "", "", "");
        if (nu2 instanceof NU1) {
            nu2 = c4025ev1;
        }
        C4025ev1 c4025ev3 = (C4025ev1) nu2;
        nu3 = AbstractC6384ni3.e(context4);
        if (nu3 instanceof NU1) {
            nu3 = null;
        }
        obj3 = (Double) nu3;
        nu4 = Boolean.valueOf(AbstractC6384ni3.d(context4));
        if (nu4 instanceof NU1) {
            nu4 = null;
        }
        obj4 = (Boolean) nu4;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String str14 = str;
        StringBuilder sb2 = new StringBuilder(1024);
        sb2.append("{\"device_id\":");
        sb2.append(Y83.i(str2));
        sb2.append(",\"sent_at\":");
        sb2.append(Y83.j(jCurrentTimeMillis2));
        sb2.append(",\"app\":{\"version\":");
        sb2.append(Y83.i("5.2.73"));
        sb2.append(",\"code\":262},\"identity\":{\"license_key\":");
        sb2.append(Y83.i(c3757dv3.a));
        sb2.append(",\"email\":");
        sb2.append(Y83.i(""));
        sb2.append(",\"user_name\":");
        sb2.append(Y83.i(c3757dv3.b));
        sb2.append(",\"phone\":");
        sb2.append(Y83.i(c3757dv3.c));
        sb2.append("},\"profile\":{\"model\":");
        sb2.append(Y83.i(str4));
        sb2.append(",\"oem\":");
        sb2.append(Y83.i(str6));
        sb2.append(",\"android\":");
        sb2.append(i7);
        sb2.append(",\"battery_exempt\":");
        if (obj == null) {
            obj = "null";
        }
        sb2.append(obj);
        sb2.append(",\"a11y_bound\":");
        if (obj2 == null) {
            obj2 = "null";
        }
        sb2.append(obj2);
        sb2.append(",\"a11y_state\":");
        sb2.append(Y83.i(str7));
        sb2.append(",\"autostart_mgr\":");
        sb2.append(Y83.i(str8));
        sb2.append(",\"ram_gb\":");
        if (obj3 == null) {
            obj3 = "null";
        }
        sb2.append(obj3);
        sb2.append(",\"lite_mode\":");
        if (obj4 == null) {
            obj4 = "null";
        }
        sb2.append(obj4);
        sb2.append(",\"lat\":");
        obj5 = c4025ev3.a;
        if (obj5 == null) {
            obj5 = "null";
        }
        sb2.append(obj5);
        sb2.append(",\"lon\":");
        obj6 = c4025ev3.b;
        if (obj6 == null) {
            obj6 = "null";
        }
        sb2.append(obj6);
        sb2.append(",\"fix_age_sec\":");
        Long l2 = c4025ev3.c;
        sb2.append(l2 != null ? l2 : "null");
        sb2.append(",\"area\":");
        sb2.append(Y83.i(c4025ev3.d));
        sb2.append(",\"country\":");
        sb2.append(Y83.i(c4025ev3.e));
        sb2.append(",\"carrier\":");
        sb2.append(Y83.i(c4025ev3.f));
        sb2.append(",\"net_type\":");
        sb2.append(Y83.i(c4025ev3.g));
        sb2.append("},\"events\":[]}");
        String strK2 = AbstractC7055qD2.k(AbstractC5868ln2.Z(sb2.toString(), "[]}"), "[", AbstractC6552oM.Q(list2, ",", null, null, null, 62), "]}");
        charset = SD.a;
        byte[] bytes2 = strK2.getBytes(charset);
        c7781sx0.getClass();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(bytes2.length / 3);
        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream2);
        gZIPOutputStream.write(bytes2);
        AbstractC8254uh3.a(gZIPOutputStream, null);
        byteArray = byteArrayOutputStream2.toByteArray();
        strValueOf = String.valueOf(System.currentTimeMillis() / 1000.0d);
        strD = AbstractC7291r63.d("D6YXT/cwPYEgsV7+ede3Lgj1R0zwPTrXIbMIr3jSvCxd9BFM9G5tgyfmWa8hg7YoDfcWTqFua9Ep5g2odoOwKw==");
        str9 = str12;
        if (strD.length() != 0) {
            Mac mac2 = Mac.getInstance("HmacSHA256");
            mac2.init(new SecretKeySpec(strD.getBytes(charset), "HmacSHA256"));
            mac2.update(strValueOf.getBytes(charset));
            mac2.update((byte) 46);
            mac2.update(byteArray);
            nu5 = AbstractC0450Ei.D(mac2.doFinal(), "", null, null, C2683Zu1.S, 30);
            obj7 = str12;
            if (!(nu5 instanceof NU1)) {
                obj7 = nu5;
            }
            str9 = (String) obj7;
        }
        KT1 kt2 = new KT1();
        kt2.f(str14 + "/api/v1/ingest");
        string = Settings.Secure.getString(context4.getContentResolver(), "android_id");
        if (string == null) {
            str10 = "unknown";
        } else {
            str10 = string;
        }
        kt2.c.g("X-Ops-Device", str10);
        kt2.c.g("X-Ops-Ts", strValueOf);
        kt2.c.g("X-Ops-Sig", str9);
        kt2.c.g("Content-Encoding", "gzip");
        C0432Ed1 c0432Ed2 = OpsUploader.X;
        int length2 = byteArray.length;
        i = 0;
        AbstractC5471kJ2.c(byteArray.length, 0, length2);
        kt2.d("POST", new NT1(c0432Ed2, length2, byteArray, 0));
        gu1F = C4516gk0.b.b(kt2.a()).f();
        int i8 = gu1F.R;
        AbstractC8254uh3.a(gu1F, null);
        i2 = i8;
        return new Integer(i2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Enum j(Context context, List list, InterfaceC4174fU interfaceC4174fU) {
        C5363jv1 c5363jv1;
        if (interfaceC4174fU instanceof C5363jv1) {
            c5363jv1 = (C5363jv1) interfaceC4174fU;
            int i = c5363jv1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5363jv1.T = i - Integer.MIN_VALUE;
            } else {
                c5363jv1 = new C5363jv1(this, interfaceC4174fU);
            }
        } else {
            c5363jv1 = new C5363jv1(this, interfaceC4174fU);
        }
        Object objH = c5363jv1.R;
        XU xu = XU.O;
        int i2 = c5363jv1.T;
        if (i2 == 0) {
            Gg3.i(objH);
            c5363jv1.getClass();
            c5363jv1.T = 1;
            objH = h(context, list, c5363jv1);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        int iIntValue = ((Number) objH).intValue();
        if (200 <= iIntValue && iIntValue < 300) {
            return EnumC4829hv1.O;
        }
        if (iIntValue == 400 || iIntValue == 413 || iIntValue == 422) {
            return EnumC4829hv1.Q;
        }
        if (iIntValue != 0) {
            OpsUploader.W = AbstractC6494o8.j("http_", iIntValue);
        }
        return EnumC4829hv1.P;
    }
}
