package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: renamed from: Oa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC1457Oa implements InterfaceC9007xX, View.OnAttachStateChangeListener {
    public final C6608oa O;
    public final InterfaceC0035Ai0 P;
    public QS Q;
    public final C1495Oj1 R = new C1495Oj1();
    public final C1599Pj1 S = new C1599Pj1();
    public final long T = 100;
    public int U = 1;
    public boolean V = true;
    public final C0346Di W = new C0346Di(0);
    public final C2053Tt X = Og3.a(1, 0, 6);
    public final Handler Y = new Handler(Looper.getMainLooper());
    public C1495Oj1 Z;
    public long a0;
    public final C1495Oj1 b0;
    public C6745p42 c0;
    public boolean d0;
    public final Z9 e0;

    public ViewOnAttachStateChangeListenerC1457Oa(C6608oa c6608oa, C3395ca c3395ca) {
        this.O = c6608oa;
        this.P = c3395ca;
        C1495Oj1 c1495Oj1 = VB0.a;
        this.Z = c1495Oj1;
        this.b0 = new C1495Oj1();
        this.c0 = new C6745p42(c6608oa.getSemanticsOwner().a(), c1495Oj1);
        this.e0 = new Z9(this, 2);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0063 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:25:0x004e, B:28:0x005b, B:30:0x0063, B:32:0x006c, B:33:0x006f, B:35:0x0073, B:36:0x007c, B:20:0x003c), top: B:48:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x006c A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:25:0x004e, B:28:0x005b, B:30:0x0063, B:32:0x006c, B:33:0x006f, B:35:0x0073, B:36:0x007c, B:20:0x003c), top: B:48:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0073 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:25:0x004e, B:28:0x005b, B:30:0x0063, B:32:0x006c, B:33:0x006f, B:35:0x0073, B:36:0x007c, B:20:0x003c), top: B:48:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x008d -> B:25:0x004e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(defpackage.InterfaceC4174fU r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.C1353Na
            if (r0 == 0) goto L13
            r0 = r9
            Na r0 = (defpackage.C1353Na) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            Na r0 = new Na
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.T
            XU r1 = defpackage.XU.O
            int r2 = r0.V
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            Ot r2 = r0.S
            Oa r5 = r0.R
            defpackage.Gg3.i(r9)     // Catch: java.lang.Throwable -> L2e
            goto L4e
        L2e:
            r9 = move-exception
            goto L9c
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L38:
            Ot r2 = r0.S
            Oa r5 = r0.R
            defpackage.Gg3.i(r9)     // Catch: java.lang.Throwable -> L2e
            goto L5b
        L40:
            defpackage.Gg3.i(r9)
            Tt r9 = r8.X     // Catch: java.lang.Throwable -> L9a
            r9.getClass()     // Catch: java.lang.Throwable -> L9a
            Ot r2 = new Ot     // Catch: java.lang.Throwable -> L9a
            r2.<init>(r9)     // Catch: java.lang.Throwable -> L9a
            r5 = r8
        L4e:
            r0.R = r5     // Catch: java.lang.Throwable -> L2e
            r0.S = r2     // Catch: java.lang.Throwable -> L2e
            r0.V = r4     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = r2.b(r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r1) goto L5b
            return r1
        L5b:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L2e
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L2e
            if (r9 == 0) goto L90
            r2.c()     // Catch: java.lang.Throwable -> L2e
            boolean r9 = r5.c()     // Catch: java.lang.Throwable -> L2e
            if (r9 == 0) goto L6f
            r5.d()     // Catch: java.lang.Throwable -> L2e
        L6f:
            boolean r9 = r5.d0     // Catch: java.lang.Throwable -> L2e
            if (r9 != 0) goto L7c
            r5.d0 = r4     // Catch: java.lang.Throwable -> L2e
            android.os.Handler r9 = r5.Y     // Catch: java.lang.Throwable -> L2e
            Z9 r6 = r5.e0     // Catch: java.lang.Throwable -> L2e
            r9.post(r6)     // Catch: java.lang.Throwable -> L2e
        L7c:
            Di r9 = r5.W     // Catch: java.lang.Throwable -> L2e
            r9.clear()     // Catch: java.lang.Throwable -> L2e
            long r6 = r5.T     // Catch: java.lang.Throwable -> L2e
            r0.R = r5     // Catch: java.lang.Throwable -> L2e
            r0.S = r2     // Catch: java.lang.Throwable -> L2e
            r0.V = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = defpackage.R03.b(r6, r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r1) goto L4e
            return r1
        L90:
            Di r9 = r5.W
            r9.clear()
            UG2 r9 = defpackage.UG2.a
            return r9
        L98:
            r5 = r8
            goto L9c
        L9a:
            r9 = move-exception
            goto L98
        L9c:
            Di r0 = r5.W
            r0.clear()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ViewOnAttachStateChangeListenerC1457Oa.a(fU):java.lang.Object");
    }

    public final C1495Oj1 b() {
        if (this.V) {
            this.V = false;
            this.Z = AbstractC9167y63.a(this.O.getSemanticsOwner());
            this.a0 = System.currentTimeMillis();
        }
        return this.Z;
    }

    public final boolean c() {
        return this.Q != null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0075 A[LOOP:0: B:13:0x0034->B:24:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0081 A[EDGE_INSN: B:77:0x0081->B:26:0x0081 BREAK  A[LOOP:0: B:13:0x0034->B:24:0x0075], SYNTHETIC] */
    public final void d() {
        String str;
        String str2;
        QS qs = this.Q;
        if (qs != null && Build.VERSION.SDK_INT >= 29) {
            C1495Oj1 c1495Oj1 = this.R;
            int i = c1495Oj1.e;
            Object obj = qs.a;
            String str3 = "TREAT_AS_VIEW_TREE_APPEARED";
            char c = 7;
            long j = -9187201950435737472L;
            int i2 = 0;
            View view = qs.b;
            if (i != 0) {
                ArrayList arrayList = new ArrayList();
                Object[] objArr = c1495Oj1.c;
                long[] jArr = c1495Oj1.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        str2 = str3;
                        if ((((~j2) << 7) & j2 & j) != j) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((j2 & 255) < 128) {
                                    arrayList.add((C5483kM2) objArr[(i3 << 3) + i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                            if (i3 != length) {
                                break;
                            }
                            i3++;
                            str3 = str2;
                            j = -9187201950435737472L;
                        } else if (i3 != length) {
                            break;
                            break;
                        } else {
                            i3++;
                            str3 = str2;
                            j = -9187201950435737472L;
                        }
                    }
                } else {
                    str2 = "TREAT_AS_VIEW_TREE_APPEARED";
                }
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    arrayList2.add(((C5483kM2) arrayList.get(i6)).a);
                }
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 34) {
                    OS.a(O9.h(obj), arrayList2);
                } else {
                    if (i7 >= 29) {
                        ViewStructure viewStructureB = NS.b(O9.h(obj), view);
                        MS.a(viewStructureB).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                        NS.d(O9.h(obj), viewStructureB);
                        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                            NS.d(O9.h(obj), (ViewStructure) arrayList2.get(i8));
                        }
                        ViewStructure viewStructureB2 = NS.b(O9.h(obj), view);
                        str3 = str2;
                        MS.a(viewStructureB2).putBoolean(str3, true);
                        NS.d(O9.h(obj), viewStructureB2);
                    }
                    c1495Oj1.a();
                }
                str3 = str2;
                c1495Oj1.a();
            }
            C1599Pj1 c1599Pj1 = this.S;
            if (c1599Pj1.d != 0) {
                ArrayList arrayList3 = new ArrayList();
                int[] iArr = c1599Pj1.b;
                long[] jArr2 = c1599Pj1.a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i9 = 0;
                    while (true) {
                        long j3 = jArr2[i9];
                        long[] jArr3 = jArr2;
                        str = str3;
                        if ((((~j3) << c) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i10 = 8 - ((~(i9 - length2)) >>> 31);
                            for (int i11 = 0; i11 < i10; i11++) {
                                if ((j3 & 255) < 128) {
                                    arrayList3.add(Integer.valueOf(iArr[(i9 << 3) + i11]));
                                }
                                j3 >>= 8;
                            }
                            if (i10 != 8) {
                                break;
                            }
                        }
                        if (i9 == length2) {
                            break;
                        }
                        i9++;
                        jArr2 = jArr3;
                        str3 = str;
                        c = 7;
                    }
                } else {
                    str = str3;
                }
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    arrayList4.add(Long.valueOf(((Number) arrayList3.get(i12)).intValue()));
                }
                long[] jArr4 = new long[arrayList4.size()];
                Iterator it = arrayList4.iterator();
                while (it.hasNext()) {
                    jArr4[i2] = ((Number) it.next()).longValue();
                    i2++;
                }
                int i13 = Build.VERSION.SDK_INT;
                if (i13 >= 34) {
                    NS.f(O9.h(obj), FL2.a(view), jArr4);
                } else if (i13 >= 29) {
                    ViewStructure viewStructureB3 = NS.b(O9.h(obj), view);
                    MS.a(viewStructureB3).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                    NS.d(O9.h(obj), viewStructureB3);
                    NS.f(O9.h(obj), FL2.a(view), jArr4);
                    ViewStructure viewStructureB4 = NS.b(O9.h(obj), view);
                    MS.a(viewStructureB4).putBoolean(str, true);
                    NS.d(O9.h(obj), viewStructureB4);
                }
                c1599Pj1.b();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0091 A[LOOP:1: B:14:0x0044->B:29:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0094 A[EDGE_INSN: B:48:0x0094->B:30:0x0094 BREAK  A[LOOP:1: B:14:0x0044->B:29:0x0091], SYNTHETIC] */
    public final void e(C6477o42 c6477o42, C6745p42 c6745p42) {
        List listH = C6477o42.h(c6477o42, true, 4);
        int size = listH.size();
        for (int i = 0; i < size; i++) {
            C6477o42 c6477o43 = (C6477o42) listH.get(i);
            if (b().b(c6477o43.g) && !c6745p42.b.c(c6477o43.g)) {
                h(c6477o43);
            }
        }
        C1495Oj1 c1495Oj1 = this.b0;
        int[] iArr = c1495Oj1.b;
        long[] jArr = c1495Oj1.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = iArr[(i2 << 3) + i4];
                            if (!b().b(i5)) {
                                C1495Oj1 c1495Oj2 = this.R;
                                if (c1495Oj2.c(i5)) {
                                    c1495Oj2.h(i5);
                                } else {
                                    this.S.a(i5);
                                }
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    } else if (i2 != length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        List listH2 = C6477o42.h(c6477o42, true, 4);
        int size2 = listH2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            C6477o42 c6477o44 = (C6477o42) listH2.get(i6);
            if (b().b(c6477o44.g)) {
                int i7 = c6477o44.g;
                if (c1495Oj1.b(i7)) {
                    Object objF = c1495Oj1.f(i7);
                    if (objF == null) {
                        Cf3.e("node not present in pruned tree before this change");
                        throw null;
                    }
                    e(c6477o44, (C6745p42) objF);
                } else {
                    continue;
                }
            }
        }
    }

    public final void f(int i, String str) {
        QS qs;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29 && (qs = this.Q) != null) {
            long j = i;
            Object obj = qs.a;
            AutofillId autofillIdA = i2 >= 29 ? NS.a(O9.h(obj), FL2.a(qs.b), j) : null;
            if (autofillIdA == null) {
                Cf3.e("Invalid content capture ID");
                throw null;
            }
            if (i2 >= 29) {
                NS.e(O9.h(obj), autofillIdA, str);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5 A[LOOP:1: B:18:0x0058->B:36:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a0 A[EDGE_INSN: B:53:0x00a0->B:34:0x00a0 BREAK  A[LOOP:1: B:18:0x0058->B:36:0x00a5], SYNTHETIC] */
    public final void g(C6477o42 c6477o42, C6745p42 c6745p42) {
        C1599Pj1 c1599Pj1 = new C1599Pj1();
        List listH = C6477o42.h(c6477o42, true, 4);
        int size = listH.size();
        int i = 0;
        while (true) {
            C2053Tt c2053Tt = this.X;
            UG2 ug2 = UG2.a;
            C0346Di c0346Di = this.W;
            HI0 hi0 = c6477o42.c;
            if (i >= size) {
                C1599Pj1 c1599Pj2 = c6745p42.b;
                int[] iArr = c1599Pj2.b;
                long[] jArr = c1599Pj2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i2 != length) {
                                break;
                                break;
                            }
                            i2++;
                        } else {
                            int i3 = 8;
                            int i4 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((j & 255) < 128) {
                                    if (!c1599Pj1.c(iArr[(i2 << 3) + i5])) {
                                        if (c0346Di.add(hi0)) {
                                            c2053Tt.s(ug2);
                                            return;
                                        }
                                        return;
                                    }
                                    i3 = 8;
                                }
                                j >>= i3;
                            }
                            if (i4 != i3) {
                                break;
                            } else if (i2 != length) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                List listH2 = C6477o42.h(c6477o42, true, 4);
                int size2 = listH2.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    C6477o42 c6477o43 = (C6477o42) listH2.get(i6);
                    if (b().b(c6477o43.g)) {
                        Object objF = this.b0.f(c6477o43.g);
                        if (objF == null) {
                            Cf3.e("node not present in pruned tree before this change");
                            throw null;
                        }
                        g(c6477o43, (C6745p42) objF);
                    }
                }
                return;
            }
            C6477o42 c6477o44 = (C6477o42) listH.get(i);
            if (b().b(c6477o44.g)) {
                C1599Pj1 c1599Pj3 = c6745p42.b;
                int i7 = c6477o44.g;
                if (!c1599Pj3.c(i7)) {
                    if (c0346Di.add(hi0)) {
                        c2053Tt.s(ug2);
                        return;
                    }
                    return;
                }
                c1599Pj1.a(i7);
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a4 A[PHI: r10
  0x00a4: PHI (r10v5 android.view.autofill.AutofillId) = (r10v4 android.view.autofill.AutofillId), (r10v11 android.view.autofill.AutofillId) binds: [B:36:0x0088, B:41:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:69:0x0110  */
    /* JADX WARN: Code duplicated, block: B:72:0x0115  */
    /* JADX WARN: Code duplicated, block: B:75:0x0125  */
    /* JADX WARN: Code duplicated, block: B:78:0x012a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0139  */
    /* JADX WARN: Code duplicated, block: B:89:0x014f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0181  */
    /* JADX WARN: Code duplicated, block: B:99:0x0184  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void h(C6477o42 c6477o42) {
        InterfaceC0139Bi0 interfaceC0139Bi0;
        int iNumberOfTrailingZeros;
        int i;
        long j;
        C5483kM2 c5483kM2;
        C8352v42 c8352v42;
        C5137j42 c5137j42;
        ViewStructure viewStructure;
        Bundle bundleA;
        Object obj;
        String str;
        Object obj2;
        List list;
        ViewStructure viewStructure2;
        Object obj3;
        C0950Jd c0950Jd;
        Object obj4;
        List list2;
        Object obj5;
        C6058mW1 c6058mW1;
        GA2 ga2D;
        C6477o42 c6477o42J;
        C6298nP1 c6298nP1P;
        AbstractC0472En1 abstractC0472En1C;
        AbstractC0472En1 abstractC0472En1;
        String strJ;
        InterfaceC0139Bi0 interfaceC0139Bi1;
        if (c()) {
            C5137j42 c5137j43 = c6477o42.d;
            Boolean bool = (Boolean) Mh3.c(c5137j43, C7548s42.w);
            int i2 = this.U;
            int i3 = 1;
            Object obj6 = null;
            obj6 = null;
            obj6 = null;
            obj6 = null;
            obj6 = null;
            LinkedHashMap linkedHashMap = c5137j43.O;
            if (i2 == 1 && AbstractC2894ag3.b(bool, Boolean.TRUE)) {
                Object obj7 = linkedHashMap.get(AbstractC4871i42.k);
                if (obj7 == null) {
                    obj7 = null;
                }
                I0 i0 = (I0) obj7;
                if (i0 != null && (interfaceC0139Bi1 = (InterfaceC0139Bi0) i0.b) != null) {
                }
            } else if (this.U == 2 && AbstractC2894ag3.b(bool, Boolean.FALSE)) {
                Object obj8 = linkedHashMap.get(AbstractC4871i42.k);
                if (obj8 == null) {
                    obj8 = null;
                }
                I0 i1 = (I0) obj8;
                if (i1 != null && (interfaceC0139Bi0 = (InterfaceC0139Bi0) i1.b) != null) {
                }
            }
            QS qs = this.Q;
            int i4 = c6477o42.g;
            if (qs != null && (i = Build.VERSION.SDK_INT) >= 29) {
                AutofillId autofillIdA = FL2.a(this.O);
                C6477o42 c6477o42J2 = c6477o42.j();
                Object obj9 = qs.a;
                if (c6477o42J2 != null) {
                    autofillIdA = i >= 29 ? NS.a(O9.h(obj9), FL2.a(qs.b), c6477o42J2.g) : null;
                    if (autofillIdA != null) {
                        j = i4;
                        if (i >= 29) {
                            c5483kM2 = new C5483kM2(NS.c(O9.h(obj9), autofillIdA, j));
                        } else {
                            c5483kM2 = null;
                        }
                        if (c5483kM2 != null) {
                            c8352v42 = C7548s42.C;
                            c5137j42 = c6477o42.d;
                            if (!c5137j42.O.containsKey(c8352v42)) {
                                viewStructure = c5483kM2.a;
                                bundleA = AbstractC5215jM2.a(viewStructure);
                                if (bundleA != null) {
                                    bundleA.putLong("android.view.contentcapture.EventTimestamp", this.a0);
                                }
                                C8352v42 c8352v43 = C7548s42.t;
                                LinkedHashMap linkedHashMap2 = c5137j42.O;
                                obj = linkedHashMap2.get(c8352v43);
                                if (obj == null) {
                                    obj = null;
                                }
                                str = (String) obj;
                                if (str != null) {
                                    viewStructure.setId(i4, null, null, str);
                                }
                                obj2 = linkedHashMap2.get(C7548s42.u);
                                if (obj2 == null) {
                                    obj2 = null;
                                }
                                list = (List) obj2;
                                viewStructure2 = c5483kM2.a;
                                if (list != null) {
                                    AbstractC5215jM2.b(viewStructure2, "android.widget.TextView");
                                    AbstractC5215jM2.e(viewStructure2, Jh3.f(list, "\n", null, 62));
                                }
                                obj3 = linkedHashMap2.get(C7548s42.x);
                                if (obj3 == null) {
                                    obj3 = null;
                                }
                                c0950Jd = (C0950Jd) obj3;
                                if (c0950Jd != null) {
                                    AbstractC5215jM2.b(viewStructure2, "android.widget.EditText");
                                    AbstractC5215jM2.e(viewStructure2, c0950Jd);
                                }
                                obj4 = linkedHashMap2.get(C7548s42.a);
                                if (obj4 == null) {
                                    obj4 = null;
                                }
                                list2 = (List) obj4;
                                if (list2 != null) {
                                    AbstractC5215jM2.c(viewStructure, Jh3.f(list2, "\n", null, 62));
                                }
                                obj5 = linkedHashMap2.get(C7548s42.s);
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                c6058mW1 = (C6058mW1) obj5;
                                if (c6058mW1 != null && (strJ = AbstractC9167y63.j(c6058mW1.a)) != null) {
                                    AbstractC5215jM2.b(viewStructure2, strJ);
                                }
                                ga2D = AbstractC9167y63.d(c5137j42);
                                if (ga2D != null) {
                                    FA2 fa2 = ga2D.a;
                                    float fC = C3298cB2.c(fa2.b.a.b);
                                    GY gy = fa2.g;
                                    AbstractC5215jM2.f(viewStructure, gy.p() * gy.a() * fC, 0, 0, 0);
                                }
                                c6477o42J = c6477o42.j();
                                c6298nP1P = C6298nP1.e;
                                if (c6477o42J != null && (abstractC0472En1C = c6477o42.c()) != null) {
                                    abstractC0472En1 = abstractC0472En1C.Z0().a0 ? abstractC0472En1C : null;
                                    if (abstractC0472En1 != null) {
                                        c6298nP1P = S03.f(c6477o42J.a, 8).P(abstractC0472En1, true);
                                    }
                                }
                                AbstractC5215jM2.d(viewStructure, (int) c6298nP1P.a, (int) c6298nP1P.b, 0, 0, (int) c6298nP1P.g(), (int) c6298nP1P.d());
                                obj6 = c5483kM2;
                            }
                        }
                    }
                } else {
                    j = i4;
                    if (i >= 29) {
                        c5483kM2 = new C5483kM2(NS.c(O9.h(obj9), autofillIdA, j));
                    } else {
                        c5483kM2 = null;
                    }
                    if (c5483kM2 != null) {
                        c8352v42 = C7548s42.C;
                        c5137j42 = c6477o42.d;
                        if (!c5137j42.O.containsKey(c8352v42)) {
                            viewStructure = c5483kM2.a;
                            bundleA = AbstractC5215jM2.a(viewStructure);
                            if (bundleA != null) {
                                bundleA.putLong("android.view.contentcapture.EventTimestamp", this.a0);
                            }
                            C8352v42 c8352v44 = C7548s42.t;
                            LinkedHashMap linkedHashMap3 = c5137j42.O;
                            obj = linkedHashMap3.get(c8352v44);
                            if (obj == null) {
                                obj = null;
                            }
                            str = (String) obj;
                            if (str != null) {
                                viewStructure.setId(i4, null, null, str);
                            }
                            obj2 = linkedHashMap3.get(C7548s42.u);
                            if (obj2 == null) {
                                obj2 = null;
                            }
                            list = (List) obj2;
                            viewStructure2 = c5483kM2.a;
                            if (list != null) {
                                AbstractC5215jM2.b(viewStructure2, "android.widget.TextView");
                                AbstractC5215jM2.e(viewStructure2, Jh3.f(list, "\n", null, 62));
                            }
                            obj3 = linkedHashMap3.get(C7548s42.x);
                            if (obj3 == null) {
                                obj3 = null;
                            }
                            c0950Jd = (C0950Jd) obj3;
                            if (c0950Jd != null) {
                                AbstractC5215jM2.b(viewStructure2, "android.widget.EditText");
                                AbstractC5215jM2.e(viewStructure2, c0950Jd);
                            }
                            obj4 = linkedHashMap3.get(C7548s42.a);
                            if (obj4 == null) {
                                obj4 = null;
                            }
                            list2 = (List) obj4;
                            if (list2 != null) {
                                AbstractC5215jM2.c(viewStructure, Jh3.f(list2, "\n", null, 62));
                            }
                            obj5 = linkedHashMap3.get(C7548s42.s);
                            if (obj5 == null) {
                                obj5 = null;
                            }
                            c6058mW1 = (C6058mW1) obj5;
                            if (c6058mW1 != null) {
                                AbstractC5215jM2.b(viewStructure2, strJ);
                            }
                            ga2D = AbstractC9167y63.d(c5137j42);
                            if (ga2D != null) {
                                FA2 fa3 = ga2D.a;
                                float fC2 = C3298cB2.c(fa3.b.a.b);
                                GY gy2 = fa3.g;
                                AbstractC5215jM2.f(viewStructure, gy2.p() * gy2.a() * fC2, 0, 0, 0);
                            }
                            c6477o42J = c6477o42.j();
                            c6298nP1P = C6298nP1.e;
                            if (c6477o42J != null) {
                                if (abstractC0472En1C.Z0().a0) {
                                }
                                if (abstractC0472En1 != null) {
                                    c6298nP1P = S03.f(c6477o42J.a, 8).P(abstractC0472En1, true);
                                }
                            }
                            AbstractC5215jM2.d(viewStructure, (int) c6298nP1P.a, (int) c6298nP1P.b, 0, 0, (int) c6298nP1P.g(), (int) c6298nP1P.d());
                            obj6 = c5483kM2;
                        }
                    }
                }
            }
            if (obj6 != null) {
                C1599Pj1 c1599Pj1 = this.S;
                if (c1599Pj1.c(i4)) {
                    int iHashCode = Integer.hashCode(i4) * (-862048943);
                    int i5 = iHashCode ^ (iHashCode << 16);
                    int i6 = i5 & 127;
                    int i7 = c1599Pj1.c;
                    int i8 = (i5 >>> 7) & i7;
                    int i9 = 0;
                    loop0: while (true) {
                        long[] jArr = c1599Pj1.a;
                        int i10 = i8 >> 3;
                        int i11 = (i8 & 7) << 3;
                        long j2 = (((-i11) >> 63) & (jArr[i10 + i3] << (64 - i11))) | (jArr[i10] >>> i11);
                        long j3 = (((long) i6) * 72340172838076673L) ^ j2;
                        for (long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                            iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i8) & i7;
                            if (c1599Pj1.b[iNumberOfTrailingZeros] == i4) {
                                break loop0;
                            }
                        }
                        if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                            iNumberOfTrailingZeros = -1;
                            break;
                        } else {
                            i9 += 8;
                            i8 = (i8 + i9) & i7;
                            i3 = 1;
                        }
                    }
                    if (iNumberOfTrailingZeros >= 0) {
                        c1599Pj1.f(iNumberOfTrailingZeros);
                    }
                } else {
                    this.R.i(i4, obj6);
                }
            }
            List listH = C6477o42.h(c6477o42, true, 4);
            int size = listH.size();
            for (int i12 = 0; i12 < size; i12++) {
                h((C6477o42) listH.get(i12));
            }
        }
    }

    public final void i(C6477o42 c6477o42) {
        if (c()) {
            int i = c6477o42.g;
            C1495Oj1 c1495Oj1 = this.R;
            if (c1495Oj1.c(i)) {
                c1495Oj1.h(i);
            } else {
                this.S.a(i);
            }
            List listH = C6477o42.h(c6477o42, true, 4);
            int size = listH.size();
            for (int i2 = 0; i2 < size; i2++) {
                i((C6477o42) listH.get(i2));
            }
        }
    }

    @Override // defpackage.InterfaceC9007xX
    public final void onStart(InterfaceC6289nN0 interfaceC6289nN0) {
        this.Q = (QS) this.P.a();
        h(this.O.getSemanticsOwner().a());
        d();
    }

    @Override // defpackage.InterfaceC9007xX
    public final void onStop(InterfaceC6289nN0 interfaceC6289nN0) {
        i(this.O.getSemanticsOwner().a());
        d();
        this.Q = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.Y.removeCallbacks(this.e0);
        this.Q = null;
    }
}
