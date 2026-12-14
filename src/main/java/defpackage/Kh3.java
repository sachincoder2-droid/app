package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class Kh3 {
    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[LOOP:0: B:19:0x004a->B:23:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(defpackage.C3204bq2 r7, defpackage.InterfaceC4174fU r8) {
        /*
            boolean r0 = r8 instanceof defpackage.C2992b32
            if (r0 == 0) goto L13
            r0 = r8
            b32 r0 = (defpackage.C2992b32) r0
            int r1 = r0.T
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.T = r1
            goto L18
        L13:
            b32 r0 = new b32
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.S
            XU r1 = defpackage.XU.O
            int r2 = r0.T
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            bq2 r7 = r0.R
            defpackage.Gg3.i(r8)
            goto L41
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            defpackage.Gg3.i(r8)
        L34:
            tJ1 r8 = defpackage.EnumC7881tJ1.P
            r0.R = r7
            r0.T = r3
            java.lang.Object r8 = r7.b(r8, r0)
            if (r8 != r1) goto L41
            goto L5d
        L41:
            sJ1 r8 = (defpackage.C7613sJ1) r8
            java.util.List r2 = r8.a
            int r4 = r2.size()
            r5 = 0
        L4a:
            if (r5 >= r4) goto L5c
            java.lang.Object r6 = r2.get(r5)
            zJ1 r6 = (defpackage.C9489zJ1) r6
            boolean r6 = defpackage.AbstractC7158qc3.c(r6)
            if (r6 != 0) goto L59
            goto L34
        L59:
            int r5 = r5 + 1
            goto L4a
        L5c:
            r1 = r8
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Kh3.a(bq2, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:49:0x0100  */
    /* JADX WARN: Code duplicated, block: B:56:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(C3204bq2 c3204bq2, InterfaceC9329yi1 interfaceC9329yi1, C0991Jn0 c0991Jn0, C7613sJ1 c7613sJ1, InterfaceC4174fU interfaceC4174fU) {
        C3259c32 c3259c32;
        S22 s22;
        List list;
        int size;
        C9489zJ1 c9489zJ1;
        if (interfaceC4174fU instanceof C3259c32) {
            c3259c32 = (C3259c32) interfaceC4174fU;
            int i = c3259c32.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3259c32.U = i - Integer.MIN_VALUE;
            } else {
                c3259c32 = new C3259c32(interfaceC4174fU);
            }
        } else {
            c3259c32 = new C3259c32(interfaceC4174fU);
        }
        Object objD = c3259c32.T;
        XU xu = XU.O;
        int i2 = c3259c32.U;
        int i3 = 0;
        if (i2 == 0) {
            Gg3.i(objD);
            C9489zJ1 c9489zJ2 = (C9489zJ1) c0991Jn0.R;
            C9489zJ1 c9489zJ3 = (C9489zJ1) c7613sJ1.a.get(0);
            if (c9489zJ2 != null) {
                long j = c9489zJ3.b - c9489zJ2.b;
                JL2 jl2 = (JL2) c0991Jn0.Q;
                if (j < jl2.b()) {
                    if (C1935Sp1.d(C1935Sp1.h(c9489zJ2.c, c9489zJ3.c)) < AbstractC9144y20.g(jl2, c9489zJ2.i)) {
                        c0991Jn0.P++;
                    } else {
                        c0991Jn0.P = 1;
                    }
                } else {
                    c0991Jn0.P = 1;
                }
            } else {
                c0991Jn0.P = 1;
            }
            c0991Jn0.R = c9489zJ3;
            C9489zJ1 c9489zJ4 = (C9489zJ1) c7613sJ1.a.get(0);
            int i4 = c0991Jn0.P;
            if (i4 != 1) {
                s22 = i4 != 2 ? C6536oI.j0 : C6536oI.i0;
            } else {
                s22 = C6536oI.h0;
            }
            if (interfaceC9329yi1.d(c9489zJ4.c, s22)) {
                C5891lt1 c5891lt1 = new C5891lt1(14, interfaceC9329yi1, s22);
                c3259c32.R = c3204bq2;
                c3259c32.S = interfaceC9329yi1;
                c3259c32.U = 2;
                objD = AbstractC9144y20.d(c3204bq2, c9489zJ4.a, c5891lt1, c3259c32);
                if (objD == xu) {
                    return xu;
                }
                if (((Boolean) objD).booleanValue()) {
                    list = c3204bq2.S.g0.a;
                    size = list.size();
                    while (i3 < size) {
                        c9489zJ1 = (C9489zJ1) list.get(i3);
                        if (AbstractC7158qc3.d(c9489zJ1)) {
                            c9489zJ1.a();
                        }
                        i3++;
                    }
                }
                interfaceC9329yi1.c();
            }
        } else if (i2 == 1) {
            InterfaceC9329yi1 interfaceC9329yi2 = c3259c32.S;
            C3204bq2 c3204bq3 = c3259c32.R;
            Gg3.i(objD);
            if (((Boolean) objD).booleanValue()) {
                List list2 = c3204bq3.S.g0.a;
                int size2 = list2.size();
                while (i3 < size2) {
                    C9489zJ1 c9489zJ5 = (C9489zJ1) list2.get(i3);
                    if (AbstractC7158qc3.d(c9489zJ5)) {
                        c9489zJ5.a();
                    }
                    i3++;
                }
            }
            interfaceC9329yi2.c();
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC9329yi1 = c3259c32.S;
            c3204bq2 = c3259c32.R;
            Gg3.i(objD);
            if (((Boolean) objD).booleanValue()) {
                list = c3204bq2.S.g0.a;
                size = list.size();
                while (i3 < size) {
                    c9489zJ1 = (C9489zJ1) list.get(i3);
                    if (AbstractC7158qc3.d(c9489zJ1)) {
                        c9489zJ1.a();
                    }
                    i3++;
                }
            }
            interfaceC9329yi1.c();
        }
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00aa A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:13:0x002b, B:36:0x00a2, B:38:0x00aa, B:40:0x00b6, B:42:0x00c2, B:43:0x00c5, B:44:0x00c8, B:45:0x00cc, B:20:0x0041, B:26:0x0065, B:28:0x0069, B:33:0x0087, B:23:0x004b), top: B:50:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6 A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:13:0x002b, B:36:0x00a2, B:38:0x00aa, B:40:0x00b6, B:42:0x00c2, B:43:0x00c5, B:44:0x00c8, B:45:0x00cc, B:20:0x0041, B:26:0x0065, B:28:0x0069, B:33:0x0087, B:23:0x004b), top: B:50:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2 A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:13:0x002b, B:36:0x00a2, B:38:0x00aa, B:40:0x00b6, B:42:0x00c2, B:43:0x00c5, B:44:0x00c8, B:45:0x00cc, B:20:0x0041, B:26:0x0065, B:28:0x0069, B:33:0x0087, B:23:0x004b), top: B:50:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00cc A[Catch: CancellationException -> 0x0030, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:13:0x002b, B:36:0x00a2, B:38:0x00aa, B:40:0x00b6, B:42:0x00c2, B:43:0x00c5, B:44:0x00c8, B:45:0x00cc, B:20:0x0041, B:26:0x0065, B:28:0x0069, B:33:0x0087, B:23:0x004b), top: B:50:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(C3204bq2 c3204bq2, InterfaceC0937Iz2 interfaceC0937Iz2, C7613sJ1 c7613sJ1, InterfaceC4174fU interfaceC4174fU) {
        C4062f32 c4062f32;
        C9489zJ1 c9489zJ1;
        List list;
        int size;
        C9489zJ1 c9489zJ2;
        if (interfaceC4174fU instanceof C4062f32) {
            c4062f32 = (C4062f32) interfaceC4174fU;
            int i = c4062f32.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4062f32.V = i - Integer.MIN_VALUE;
            } else {
                c4062f32 = new C4062f32(interfaceC4174fU);
            }
        } else {
            c4062f32 = new C4062f32(interfaceC4174fU);
        }
        Object objC = c4062f32.U;
        XU xu = XU.O;
        int i2 = c4062f32.V;
        boolean z = true;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    C9489zJ1 c9489zJ3 = c4062f32.T;
                    interfaceC0937Iz2 = c4062f32.S;
                    C3204bq2 c3204bq3 = c4062f32.R;
                    Gg3.i(objC);
                    c9489zJ1 = c9489zJ3;
                    c3204bq2 = c3204bq3;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0937Iz2 = c4062f32.S;
                    c3204bq2 = c4062f32.R;
                    Gg3.i(objC);
                }
                if (((Boolean) objC).booleanValue()) {
                    list = c3204bq2.S.g0.a;
                    size = list.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        c9489zJ2 = (C9489zJ1) list.get(i3);
                        if (AbstractC7158qc3.d(c9489zJ2)) {
                            c9489zJ2.a();
                        }
                    }
                    interfaceC0937Iz2.a();
                } else {
                    interfaceC0937Iz2.onCancel();
                }
                return UG2.a;
            }
            Gg3.i(objC);
            c9489zJ1 = (C9489zJ1) AbstractC6552oM.I(c7613sJ1.a);
            long j = c9489zJ1.a;
            c4062f32.R = c3204bq2;
            c4062f32.S = interfaceC0937Iz2;
            c4062f32.T = c9489zJ1;
            c4062f32.V = 1;
            objC = AbstractC9144y20.c(j, c4062f32, c3204bq2);
            if (objC == xu) {
                return xu;
            }
            C9489zJ1 c9489zJ4 = (C9489zJ1) objC;
            if (c9489zJ4 != null) {
                long j2 = c9489zJ4.c;
                if (C1935Sp1.d(C1935Sp1.h(c9489zJ1.c, j2)) >= AbstractC9144y20.g(c3204bq2.g(), c9489zJ1.i)) {
                    z = false;
                }
                if (z) {
                    interfaceC0937Iz2.c(j2);
                    long j3 = c9489zJ4.a;
                    C7376rR0 c7376rR0 = new C7376rR0(interfaceC0937Iz2, 1);
                    c4062f32.R = c3204bq2;
                    c4062f32.S = interfaceC0937Iz2;
                    c4062f32.T = null;
                    c4062f32.V = 2;
                    objC = AbstractC9144y20.d(c3204bq2, j3, c7376rR0, c4062f32);
                    if (objC == xu) {
                        return xu;
                    }
                    if (((Boolean) objC).booleanValue()) {
                        list = c3204bq2.S.g0.a;
                        size = list.size();
                        while (i3 < size) {
                            c9489zJ2 = (C9489zJ1) list.get(i3);
                            if (AbstractC7158qc3.d(c9489zJ2)) {
                                c9489zJ2.a();
                            }
                        }
                        interfaceC0937Iz2.a();
                    } else {
                        interfaceC0937Iz2.onCancel();
                    }
                }
            }
            return UG2.a;
        } catch (CancellationException e) {
            interfaceC0937Iz2.onCancel();
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0078 A[Catch: all -> 0x0030, TryCatch #0 {, blocks: (B:4:0x000c, B:6:0x0024, B:8:0x0028, B:13:0x0033, B:17:0x003c, B:20:0x0048, B:22:0x004c, B:23:0x0050, B:40:0x0089, B:25:0x0054, B:41:0x008c, B:28:0x005d, B:31:0x0066, B:37:0x0078, B:34:0x006f, B:38:0x0081, B:44:0x0091, B:45:0x0095, B:67:0x00db, B:47:0x0099, B:69:0x00e0, B:71:0x00e7, B:50:0x00a2, B:53:0x00ab, B:59:0x00bd, B:63:0x00c6, B:56:0x00b4, B:65:0x00d3), top: B:151:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:41:0x008c A[Catch: all -> 0x0030, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x000c, B:6:0x0024, B:8:0x0028, B:13:0x0033, B:17:0x003c, B:20:0x0048, B:22:0x004c, B:23:0x0050, B:40:0x0089, B:25:0x0054, B:41:0x008c, B:28:0x005d, B:31:0x0066, B:37:0x0078, B:34:0x006f, B:38:0x0081, B:44:0x0091, B:45:0x0095, B:67:0x00db, B:47:0x0099, B:69:0x00e0, B:71:0x00e7, B:50:0x00a2, B:53:0x00ab, B:59:0x00bd, B:63:0x00c6, B:56:0x00b4, B:65:0x00d3), top: B:151:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e0 A[Catch: all -> 0x0030, TryCatch #0 {, blocks: (B:4:0x000c, B:6:0x0024, B:8:0x0028, B:13:0x0033, B:17:0x003c, B:20:0x0048, B:22:0x004c, B:23:0x0050, B:40:0x0089, B:25:0x0054, B:41:0x008c, B:28:0x005d, B:31:0x0066, B:37:0x0078, B:34:0x006f, B:38:0x0081, B:44:0x0091, B:45:0x0095, B:67:0x00db, B:47:0x0099, B:69:0x00e0, B:71:0x00e7, B:50:0x00a2, B:53:0x00ab, B:59:0x00bd, B:63:0x00c6, B:56:0x00b4, B:65:0x00d3), top: B:151:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e5  */
    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x0050. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:45:0x0095. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static JSONObject d(Context context, String str, Integer num) throws JSONException {
        boolean z;
        Object c4789hl1;
        Object c4789hl2;
        int iIntValue;
        String strG;
        String str2;
        String str3;
        boolean z2;
        String str4;
        C8806wl1.a.c(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C6931pl1 c6931pl1 = C8806wl1.b;
        synchronized (c6931pl1) {
            String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
            if (!C6931pl1.u.contains(lowerCase)) {
                if (c6931pl1.b) {
                    switch (lowerCase.hashCode()) {
                        case 96673:
                            if (!lowerCase.equals("all")) {
                                c4789hl2 = C5056il1.c;
                            } else {
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 15;
                                }
                                int i = AbstractC9316yf3.i(iIntValue, 1, 120);
                                c6931pl1.c = (((long) i) * 60000) + jCurrentTimeMillis;
                                c6931pl1.d = true;
                                c4789hl1 = new C5323jl1(i, c6931pl1.c);
                                c4789hl2 = c4789hl1;
                            }
                            break;
                        case 3373343:
                            if (!lowerCase.equals("naam")) {
                                c4789hl2 = C5056il1.c;
                            }
                            if (c6931pl1.c > jCurrentTimeMillis) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c6931pl1.c = 0L;
                            c6931pl1.d = false;
                            c4789hl1 = new C4789hl1(z, false);
                            c4789hl2 = c4789hl1;
                            break;
                        case 3373707:
                            if (!lowerCase.equals("name")) {
                                c4789hl2 = C5056il1.c;
                            }
                            if (c6931pl1.c > jCurrentTimeMillis) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c6931pl1.c = 0L;
                            c6931pl1.d = false;
                            c4789hl1 = new C4789hl1(z, false);
                            c4789hl2 = c4789hl1;
                            break;
                        case 3417674:
                            if (!lowerCase.equals("open")) {
                                c4789hl2 = C5056il1.c;
                            }
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 15;
                            }
                            int i2 = AbstractC9316yf3.i(iIntValue, 1, 120);
                            c6931pl1.c = (((long) i2) * 60000) + jCurrentTimeMillis;
                            c6931pl1.d = true;
                            c4789hl1 = new C5323jl1(i2, c6931pl1.c);
                            c4789hl2 = c4789hl1;
                            break;
                        case 102030893:
                            if (!lowerCase.equals("khula")) {
                                c4789hl2 = C5056il1.c;
                            }
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 15;
                            }
                            int i3 = AbstractC9316yf3.i(iIntValue, 1, 120);
                            c6931pl1.c = (((long) i3) * 60000) + jCurrentTimeMillis;
                            c6931pl1.d = true;
                            c4789hl1 = new C5323jl1(i3, c6931pl1.c);
                            c4789hl2 = c4789hl1;
                            break;
                        default:
                            c4789hl2 = C5056il1.c;
                            break;
                    }
                } else {
                    switch (lowerCase.hashCode()) {
                        case 96673:
                            if (!lowerCase.equals("all")) {
                                c4789hl2 = C5056il1.c;
                            } else {
                                c4789hl2 = C5056il1.b;
                            }
                            break;
                        case 3373343:
                            if (!lowerCase.equals("naam")) {
                                c4789hl2 = C5056il1.c;
                            } else {
                                c6931pl1.g(true);
                                c4789hl2 = new C4789hl1(false, true);
                            }
                            break;
                        case 3373707:
                            if (!lowerCase.equals("name")) {
                                c4789hl2 = C5056il1.c;
                            } else {
                                c6931pl1.g(true);
                                c4789hl2 = new C4789hl1(false, true);
                            }
                            break;
                        case 3417674:
                            if (!lowerCase.equals("open")) {
                                c4789hl2 = C5056il1.c;
                            } else {
                                c4789hl2 = C5056il1.b;
                            }
                            break;
                        case 102030893:
                            if (!lowerCase.equals("khula")) {
                                c4789hl2 = C5056il1.c;
                            } else {
                                c4789hl2 = C5056il1.b;
                            }
                            break;
                        default:
                            c4789hl2 = C5056il1.c;
                            break;
                    }
                }
            } else if (c6931pl1.b) {
                boolean z3 = c6931pl1.c > jCurrentTimeMillis;
                c6931pl1.g(false);
                c4789hl2 = new C5591kl1(true, z3);
            } else {
                c4789hl2 = new C5591kl1(false, false);
            }
        }
        boolean z4 = c4789hl2 instanceof C5323jl1;
        if (z4) {
            try {
                context.getApplicationContext().getSharedPreferences("maya_name_only", 0).edit().putLong("open_until", ((C5323jl1) c4789hl2).c).putInt("open_boot", C8806wl1.a(context)).apply();
            } catch (Throwable unused) {
            }
            File file = AbstractC3806e6.a;
            C5323jl1 c5323jl1 = (C5323jl1) c4789hl2;
            long j = c5323jl1.c;
            int i4 = c5323jl1.b;
            StringBuilder sb = new StringBuilder("NAME mode open until=");
            sb.append(j);
            sb.append(" min=");
            sb.append(i4);
            AbstractC0094Ax.y(sb, " by=voice");
        } else {
            if (c4789hl2 instanceof C4789hl1) {
                try {
                    SharedPreferences.Editor editorRemove = context.getApplicationContext().getSharedPreferences("maya_name_only", 0).edit().remove("open_until").remove("open_boot");
                    if (((C4789hl1) c4789hl2).c) {
                        editorRemove.putBoolean("on", true);
                    }
                    editorRemove.apply();
                } catch (Throwable unused2) {
                }
                C4789hl1 c4789hl3 = (C4789hl1) c4789hl2;
                if (c4789hl3.c) {
                    C2544Yl2 c2544Yl2 = C8806wl1.c;
                    Boolean bool = Boolean.TRUE;
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, bool);
                    AbstractC3806e6.c("NAME setting on by=voice");
                }
                File file2 = AbstractC3806e6.a;
                z2 = c4789hl3.b;
                str4 = "NAME mode name until=0 by=voice was_open=";
            } else if (c4789hl2 instanceof C5591kl1) {
                C5591kl1 c5591kl1 = (C5591kl1) c4789hl2;
                if (c5591kl1.b) {
                    try {
                        context.getApplicationContext().getSharedPreferences("maya_name_only", 0).edit().putBoolean("on", false).remove("open_until").remove("open_boot").apply();
                    } catch (Throwable unused3) {
                    }
                    C2544Yl2 c2544Yl3 = C8806wl1.c;
                    Boolean bool2 = Boolean.FALSE;
                    c2544Yl3.getClass();
                    c2544Yl3.j(null, bool2);
                    AbstractC3806e6.c("NAME setting off by=voice");
                    z2 = c5591kl1.c;
                    str4 = "NAME mode off until=0 by=voice was_open=";
                } else {
                    AbstractC3806e6.c("NAME mode off asked why=already_off");
                }
            } else if (c4789hl2.equals(C5056il1.b)) {
                AbstractC3806e6.c("NAME mode open asked why=already_off");
            } else if (c4789hl2.equals(C5056il1.c)) {
                AbstractC3806e6.c("NAME mode refused why=unknown_mode");
            }
            AbstractC6079mb1.k(str4, z2);
        }
        C8806wl1.d(jCurrentTimeMillis);
        if (z4 || (c4789hl2 instanceof C4789hl1) || ((c4789hl2 instanceof C5591kl1) && ((C5591kl1) c4789hl2).b)) {
            try {
                InterfaceC0035Ai0 interfaceC0035Ai0 = C8806wl1.h;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                }
            } catch (Throwable unused4) {
            }
        }
        if (c4789hl2.equals(C5056il1.b)) {
            strG = "Naam wala mode abhi band hai: bina naam ke bhi har baat sun rahi hu, kuch badalna nahi pada.";
            str2 = "success";
            str3 = "message";
        } else {
            if (c4789hl2.equals(C5056il1.c)) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "mode me 'name' (sirf naam lene pe suno), 'open' (thodi der bina naam ke suno) ya 'off' (naam wala mode hamesha ke liye band) bhejo.", false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "needs_input");
                return jSONObjectR;
            }
            if (c4789hl2 instanceof C5591kl1) {
                strG = ((C5591kl1) c4789hl2).b ? "Ho gaya: naam wala mode band. Ab bina naam ke bhi har baat sunungi. Wapas chahiye ho to 'sirf naam lene pe suno' bolna." : "Naam wala mode pehle se band hai: bina naam ke bhi har baat sun rahi hu, kuch badalna nahi pada.";
                str2 = "success";
                str3 = "message";
            } else if (c4789hl2 instanceof C4789hl1) {
                C4789hl1 c4789hl4 = (C4789hl1) c4789hl2;
                strG = (c4789hl4.c || c4789hl4.b) ? "Ho gaya: ab sirf naam lene pe sunungi. Mujhse kuch kehna ho to pehle mera naam lena." : "Pehle se naam wala mode hai: naam lene pe hi sunungi.";
                str2 = "success";
                str3 = "message";
            } else {
                if (!z4) {
                    throw new C6288nN();
                }
                strG = AbstractC1329Mu.g("Ho gaya: agle ", ((C5323jl1) c4789hl2).b, " minute bina naam ke bhi sunungi, uske baad phir sirf naam lene pe.");
                str2 = "success";
                str3 = "message";
            }
        }
        return AbstractC0094Ax.r(str2, str3, strG, true);
    }

    public static final boolean e(C7613sJ1 c7613sJ1) {
        List list = c7613sJ1.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!AbstractC9301yc3.f(((C9489zJ1) list.get(i)).i, 2)) {
                return false;
            }
        }
        return true;
    }
}
