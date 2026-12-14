package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import android.view.WindowManager;
import java.io.IOException;
import java.io.Serializable;
import java.text.Bidi;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: renamed from: x5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8890x5 implements InterfaceC6983py1, BN {
    public static int g = Integer.MIN_VALUE;
    public static int h;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public /* synthetic */ C8890x5(int i, boolean z) {
        this.a = i;
    }

    public static E93 E(HH2 hh2, FA fa) {
        C7606sH2 c7606sH2;
        C3816e8 c3816e8;
        Object nu1;
        E93 c3281c8;
        String str = hh2.d;
        String str2 = hh2.c;
        if (str == null) {
            if (fa == null || (c7606sH2 = (C7606sH2) fa.c) == null || (c3816e8 = c7606sH2.a) == null) {
                return null;
            }
            if (!AbstractC2894ag3.b(c3816e8.b, str2)) {
                c3816e8 = null;
            }
            if (c3816e8 != null) {
                return new C3281c8(c3816e8);
            }
            return null;
        }
        int i = hh2.b;
        if (str == null || AbstractC8011tn2.o(str)) {
            return new C3549d8(1, "no pack");
        }
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null) {
            return new C3549d8(1, "not json");
        }
        HashMap map = new HashMap(jSONObject.length() * 2);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            String str3 = objOpt instanceof String ? (String) objOpt : null;
            if (str3 != null) {
                map.put(next, str3);
            }
        }
        if (map.isEmpty()) {
            return new C3549d8(1, "empty pack");
        }
        if (i < 1) {
            c3281c8 = new C3549d8(2, AbstractC1329Mu.g("pack v", i, ", this build needs v1"));
        } else {
            List list = AbstractC3014b8.f;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                CharSequence charSequence = (CharSequence) map.get((String) obj);
                if (charSequence == null || charSequence.length() == 0) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                return new C3549d8(3, "missing ".concat(AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList, 4), ",", null, null, null, 62)));
            }
            if (AbstractC8011tn2.o(str2)) {
                return new C3549d8(1, "no id");
            }
            c3281c8 = new C3281c8(new C3816e8(i, str2, PU0.l(map)));
        }
        return c3281c8;
    }

    public static C8890x5 p(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        C8890x5 c8890x5 = new C8890x5(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) c8890x5.e)) {
            try {
                ((ArrayDeque) c8890x5.e).clear();
                String string = ((SharedPreferences) c8890x5.b).getString((String) c8890x5.c, "");
                if (!TextUtils.isEmpty(string) && string.contains((String) c8890x5.d)) {
                    String[] strArrSplit = string.split((String) c8890x5.d, -1);
                    int length = strArrSplit.length;
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            ((ArrayDeque) c8890x5.e).add(str);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c8890x5;
    }

    public int A(int i, int i2) {
        while (i > i2) {
            char cCharAt = ((Layout) this.b).getText().charAt(i - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((AbstractC2894ag3.c(cCharAt, 8192) < 0 || AbstractC2894ag3.c(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                break;
            }
            i--;
        }
        return i;
    }

    public void B(InterfaceC1446Nx0 interfaceC1446Nx0) {
        AbstractC3672db3.d();
        if (((C8157uL1) this.c) == null) {
            Objects.toString(interfaceC1446Nx0);
            interfaceC1446Nx0.close();
            return;
        }
        Object obj = interfaceC1446Nx0.p().c().a.get(((C8157uL1) this.c).g);
        Objects.requireNonNull(obj);
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        HashSet hashSet = (HashSet) this.b;
        Re3.f("Received an unexpected stage id" + iIntValue, hashSet.contains(num));
        hashSet.remove(num);
        C0150Bl c0150Bl = (C0150Bl) this.e;
        Objects.requireNonNull(c0150Bl);
        c0150Bl.a.a(interfaceC1446Nx0);
        if (hashSet.isEmpty()) {
            C8157uL1 c8157uL1 = (C8157uL1) this.c;
            this.c = null;
            TT1 tt1 = c8157uL1.f;
            tt1.getClass();
            AbstractC3672db3.d();
            if (tt1.g) {
                return;
            }
            tt1.e.b(null);
        }
    }

    public void C(C8157uL1 c8157uL1) {
        AbstractC3672db3.d();
        Re3.f("Too many acquire images. Close image to be able to process next.", s() > 0);
        C8157uL1 c8157uL2 = (C8157uL1) this.c;
        HashSet hashSet = (HashSet) this.b;
        Re3.f("The previous request is not complete", c8157uL2 == null || hashSet.isEmpty());
        this.c = c8157uL1;
        hashSet.addAll(c8157uL1.h);
        C0150Bl c0150Bl = (C0150Bl) this.e;
        Objects.requireNonNull(c0150Bl);
        c0150Bl.b.a(c8157uL1);
        Z03.a(c8157uL1.i, new RA0(5, this, c8157uL1), AbstractC3162bg3.b());
    }

    public KH2 D(String str, Long l) {
        Object nu1;
        try {
            nu1 = (KH2) ((InterfaceC0555Fi0) this.b).j(str, l);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            nu1 = new JH2(1, thA.getClass().getSimpleName());
        }
        return (KH2) nu1;
    }

    public void F(C3879eN0 c3879eN0) {
        synchronized (this.b) {
            try {
                InterfaceC6289nN0 interfaceC6289nN0P = c3879eN0.p();
                C2229Vl c2229Vl = new C2229Vl(interfaceC6289nN0P, c3879eN0.Q.R);
                C4147fN0 c4147fN0V = v(interfaceC6289nN0P);
                Set hashSet = c4147fN0V != null ? (Set) ((HashMap) this.d).get(c4147fN0V) : new HashSet();
                hashSet.add(c2229Vl);
                ((HashMap) this.c).put(c2229Vl, c3879eN0);
                if (c4147fN0V == null) {
                    C4147fN0 c4147fN0 = new C4147fN0(interfaceC6289nN0P, this);
                    ((HashMap) this.d).put(c4147fN0, hashSet);
                    interfaceC6289nN0P.f().a(c4147fN0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void G(C0195Bw0 c0195Bw0) {
        boolean z;
        AbstractC3672db3.d();
        C8157uL1 c8157uL1 = (C8157uL1) this.c;
        if (c8157uL1 != null) {
            TT1 tt1 = c8157uL1.f;
            tt1.getClass();
            AbstractC3672db3.d();
            if (tt1.g) {
                return;
            }
            C0466Em c0466Em = tt1.a;
            c0466Em.getClass();
            AbstractC3672db3.d();
            int i = c0466Em.a;
            if (i > 0) {
                z = true;
                c0466Em.a = i - 1;
            } else {
                z = false;
            }
            if (!z) {
                AbstractC3672db3.d();
                c0466Em.getClass();
                c0466Em.b.execute(new PO1(4, c0466Em, c0195Bw0));
            }
            tt1.a();
            tt1.e.c(c0195Bw0);
            if (z) {
                C2944as2 c2944as2 = tt1.b;
                c2944as2.getClass();
                AbstractC3672db3.d();
                c2944as2.O.addFirst(c0466Em);
                c2944as2.b();
            }
        }
    }

    public void H(InterfaceC6289nN0 interfaceC6289nN0) {
        synchronized (this.b) {
            try {
                if (z(interfaceC6289nN0)) {
                    if (((ArrayDeque) this.e).isEmpty()) {
                        ((ArrayDeque) this.e).push(interfaceC6289nN0);
                    } else {
                        C0734Hb c0734Hb = (C0734Hb) this.f;
                        if (c0734Hb == null || c0734Hb.a != 2) {
                            InterfaceC6289nN0 interfaceC6289nN1 = (InterfaceC6289nN0) ((ArrayDeque) this.e).peek();
                            if (!interfaceC6289nN0.equals(interfaceC6289nN1)) {
                                K(interfaceC6289nN1);
                                ((ArrayDeque) this.e).remove(interfaceC6289nN0);
                                ((ArrayDeque) this.e).push(interfaceC6289nN0);
                            }
                        }
                    }
                    L(interfaceC6289nN0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void I(InterfaceC6289nN0 interfaceC6289nN0) {
        synchronized (this.b) {
            try {
                ((ArrayDeque) this.e).remove(interfaceC6289nN0);
                K(interfaceC6289nN0);
                if (!((ArrayDeque) this.e).isEmpty()) {
                    L((InterfaceC6289nN0) ((ArrayDeque) this.e).peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public YO1 J(Executor executor, InterfaceC7379rS interfaceC7379rS) {
        long j;
        C6397nm c6397nm;
        int i;
        C6397nm c6397nm2;
        Re3.e(executor, "Listener Executor can't be null.");
        this.f = executor;
        this.e = interfaceC7379rS;
        final VO1 vo1 = (VO1) this.c;
        vo1.getClass();
        synchronized (vo1.f) {
            try {
                j = vo1.m + 1;
                vo1.m = j;
                c6397nm = null;
                i = 0;
                switch (vo1.h.ordinal()) {
                    case 0:
                    case 3:
                    case 6:
                    case 7:
                    case 8:
                        UO1 uo1 = vo1.h;
                        UO1 uo2 = UO1.R;
                        if (uo1 == uo2) {
                            Re3.f("Expected recorder to be idle but a recording is either pending or in progress.", vo1.k == null && vo1.l == null);
                        }
                        try {
                            C6397nm c6397nm3 = new C6397nm((P63) this.d, (Executor) this.f, (InterfaceC7379rS) this.e, j);
                            c6397nm3.g((Context) this.b);
                            vo1.l = c6397nm3;
                            UO1 uo3 = vo1.h;
                            if (uo3 == uo2) {
                                vo1.z(UO1.P);
                                final int i2 = 0;
                                vo1.c.execute(new Runnable() { // from class: IO1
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
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z;
                                        C6397nm c6397nmP;
                                        int i3;
                                        C6397nm c6397nm4;
                                        switch (i2) {
                                            case 0:
                                                VO1 vo2 = vo1;
                                                synchronized (vo2.f) {
                                                    try {
                                                        int iOrdinal = vo2.h.ordinal();
                                                        boolean z2 = true;
                                                        z = false;
                                                        i3 = 0;
                                                        c6397nmP = null;
                                                        if (iOrdinal != 1) {
                                                            if (iOrdinal != 2) {
                                                            }
                                                            c6397nm4 = null;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        if (vo2.k == null && !vo2.U) {
                                                            if (vo2.a0 == 3) {
                                                                C6397nm c6397nm5 = vo2.l;
                                                                vo2.l = null;
                                                                vo2.w();
                                                                Set set = VO1.b0;
                                                                boolean z3 = z2;
                                                                c6397nm4 = c6397nm5;
                                                                i3 = 4;
                                                                z = z3;
                                                            } else if (vo2.B != null) {
                                                                c6397nmP = vo2.p(vo2.h);
                                                                i3 = 0;
                                                                z = z2;
                                                                c6397nm4 = null;
                                                            }
                                                        }
                                                        z = z2;
                                                        c6397nm4 = null;
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                    break;
                                                }
                                                if (c6397nmP != null) {
                                                    vo2.C(c6397nmP, z);
                                                    return;
                                                } else {
                                                    if (c6397nm4 != null) {
                                                        vo2.i(c6397nm4, i3);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            default:
                                                VO1 vo3 = vo1;
                                                C1105Kp2 c1105Kp2 = vo3.v;
                                                if (c1105Kp2 == null) {
                                                    throw new AssertionError("surface request is required to retry initialization.");
                                                }
                                                vo3.g(c1105Kp2, vo3.Y);
                                                return;
                                        }
                                    }
                                });
                            } else if (uo3 == UO1.W) {
                                vo1.z(UO1.P);
                                final int i3 = 1;
                                vo1.c.execute(new Runnable() { // from class: IO1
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
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z;
                                        C6397nm c6397nmP;
                                        int i4;
                                        C6397nm c6397nm4;
                                        switch (i3) {
                                            case 0:
                                                VO1 vo2 = vo1;
                                                synchronized (vo2.f) {
                                                    try {
                                                        int iOrdinal = vo2.h.ordinal();
                                                        boolean z2 = true;
                                                        z = false;
                                                        i4 = 0;
                                                        c6397nmP = null;
                                                        if (iOrdinal != 1) {
                                                            if (iOrdinal != 2) {
                                                            }
                                                            c6397nm4 = null;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        if (vo2.k == null && !vo2.U) {
                                                            if (vo2.a0 == 3) {
                                                                C6397nm c6397nm5 = vo2.l;
                                                                vo2.l = null;
                                                                vo2.w();
                                                                Set set = VO1.b0;
                                                                boolean z3 = z2;
                                                                c6397nm4 = c6397nm5;
                                                                i4 = 4;
                                                                z = z3;
                                                            } else if (vo2.B != null) {
                                                                c6397nmP = vo2.p(vo2.h);
                                                                i4 = 0;
                                                                z = z2;
                                                                c6397nm4 = null;
                                                            }
                                                        }
                                                        z = z2;
                                                        c6397nm4 = null;
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                    break;
                                                }
                                                if (c6397nmP != null) {
                                                    vo2.C(c6397nmP, z);
                                                    return;
                                                } else {
                                                    if (c6397nm4 != null) {
                                                        vo2.i(c6397nm4, i4);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            default:
                                                VO1 vo3 = vo1;
                                                C1105Kp2 c1105Kp2 = vo3.v;
                                                if (c1105Kp2 == null) {
                                                    throw new AssertionError("surface request is required to retry initialization.");
                                                }
                                                vo3.g(c1105Kp2, vo3.Y);
                                                return;
                                        }
                                    }
                                });
                            } else {
                                vo1.z(UO1.P);
                            }
                            e = null;
                        } catch (IOException e) {
                            e = e;
                            i = 5;
                        }
                        break;
                    case 1:
                    case 2:
                        c6397nm2 = vo1.l;
                        c6397nm2.getClass();
                        c6397nm = c6397nm2;
                        e = null;
                        break;
                    case 4:
                    case 5:
                        c6397nm2 = vo1.k;
                        c6397nm = c6397nm2;
                        e = null;
                        break;
                    default:
                        e = null;
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c6397nm != null) {
            throw new IllegalStateException("A recording is already in progress. Previous recordings must be stopped before a new recording can be started.");
        }
        if (i == 0) {
            return new YO1((VO1) this.c, j, (P63) this.d, false);
        }
        Objects.toString(e);
        vo1.i(new C6397nm((P63) this.d, (Executor) this.f, (InterfaceC7379rS) this.e, j), i);
        return new YO1((VO1) this.c, j, (P63) this.d, true);
    }

    public void K(InterfaceC6289nN0 interfaceC6289nN0) {
        synchronized (this.b) {
            try {
                C4147fN0 c4147fN0V = v(interfaceC6289nN0);
                if (c4147fN0V == null) {
                    return;
                }
                Iterator it = ((Set) ((HashMap) this.d).get(c4147fN0V)).iterator();
                while (it.hasNext()) {
                    C3879eN0 c3879eN0 = (C3879eN0) ((HashMap) this.c).get((C2229Vl) it.next());
                    c3879eN0.getClass();
                    c3879eN0.r();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void L(InterfaceC6289nN0 interfaceC6289nN0) {
        synchronized (this.b) {
            try {
                Iterator it = ((Set) ((HashMap) this.d).get(v(interfaceC6289nN0))).iterator();
                while (it.hasNext()) {
                    C3879eN0 c3879eN0 = (C3879eN0) ((HashMap) this.c).get((C2229Vl) it.next());
                    c3879eN0.getClass();
                    if (!c3879eN0.q().isEmpty()) {
                        c3879eN0.s();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC6983py1
    public float a() {
        return ((Number) ((InterfaceC2793aJ0) this.d).getValue()).floatValue();
    }

    @Override // defpackage.BN
    public Object b(Class cls) {
        if (!((Set) this.b).contains(C3345cN1.a(cls))) {
            throw new C6288nN("Attempting to request an undeclared dependency " + cls + ".");
        }
        Object objB = ((BN) this.f).b(cls);
        if (!cls.equals(QM1.class)) {
            return objB;
        }
        return new KU1();
    }

    @Override // defpackage.BN
    public LM1 c(C3345cN1 c3345cN1) {
        if (((Set) this.e).contains(c3345cN1)) {
            return ((BN) this.f).c(c3345cN1);
        }
        throw new C6288nN("Attempting to request an undeclared dependency Provider<Set<" + c3345cN1 + ">>.");
    }

    @Override // defpackage.InterfaceC6983py1
    public boolean d() {
        ArrayList arrayList = (ArrayList) this.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((C6715oy1) arrayList.get(i)).a.d()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.BN
    public Set e(C3345cN1 c3345cN1) {
        if (((Set) this.d).contains(c3345cN1)) {
            return ((BN) this.f).e(c3345cN1);
        }
        throw new C6288nN("Attempting to request an undeclared dependency Set<" + c3345cN1 + ">.");
    }

    @Override // defpackage.BN
    public LM1 f(Class cls) {
        return g(C3345cN1.a(cls));
    }

    @Override // defpackage.BN
    public LM1 g(C3345cN1 c3345cN1) {
        if (((Set) this.c).contains(c3345cN1)) {
            return ((BN) this.f).g(c3345cN1);
        }
        throw new C6288nN("Attempting to request an undeclared dependency Provider<" + c3345cN1 + ">.");
    }

    @Override // defpackage.BN
    public Object h(C3345cN1 c3345cN1) {
        if (((Set) this.b).contains(c3345cN1)) {
            return ((BN) this.f).h(c3345cN1);
        }
        throw new C6288nN("Attempting to request an undeclared dependency " + c3345cN1 + ".");
    }

    @Override // defpackage.InterfaceC6983py1
    public float i() {
        return ((Number) ((InterfaceC2793aJ0) this.e).getValue()).floatValue();
    }

    public void j() {
        Object nu1;
        BH2 bh2 = (BH2) this.c;
        try {
            ((C4888i8) bh2).b();
            nu1 = null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        C5911ly1 c5911ly1 = (C5911ly1) nu1;
        if (c5911ly1 == null) {
            return;
        }
        AbstractC9355yo2.m(c5911ly1.O);
        try {
            ((C4888i8) bh2).c(Je3.a((C7071qH2) c5911ly1.P, (C7338rH2) ((InterfaceC0035Ai0) this.d).a()));
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    public Bidi k(int i) {
        Bidi bidi;
        boolean[] zArr = (boolean[]) this.e;
        boolean z = zArr[i];
        ArrayList arrayList = (ArrayList) this.d;
        if (z) {
            return (Bidi) arrayList.get(i);
        }
        ArrayList arrayList2 = (ArrayList) this.c;
        int iIntValue = i == 0 ? 0 : ((Number) arrayList2.get(i - 1)).intValue();
        int iIntValue2 = ((Number) arrayList2.get(i)).intValue();
        int i2 = iIntValue2 - iIntValue;
        char[] cArr = (char[]) this.f;
        if (cArr == null || cArr.length < i2) {
            cArr = new char[i2];
        }
        char[] cArr2 = cArr;
        Layout layout = (Layout) this.b;
        TextUtils.getChars(layout.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i2)) {
            bidi = new Bidi(cArr2, 0, null, 0, i2, layout.getParagraphDirection(layout.getLineForOffset(x(i))) == -1 ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        } else {
            bidi = null;
        }
        arrayList.set(i, bidi);
        zArr[i] = true;
        if (bidi != null) {
            char[] cArr3 = (char[]) this.f;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.f = cArr2;
        return bidi;
    }

    public void l(C3879eN0 c3879eN0, List list, List list2, C0734Hb c0734Hb) {
        synchronized (this.b) {
            Re3.c(!list2.isEmpty());
            this.f = c0734Hb;
            InterfaceC6289nN0 interfaceC6289nN0P = c3879eN0.p();
            Set set = (Set) ((HashMap) this.d).get(v(interfaceC6289nN0P));
            C0734Hb c0734Hb2 = (C0734Hb) this.f;
            if (c0734Hb2 == null || c0734Hb2.a != 2) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    C3879eN0 c3879eN1 = (C3879eN0) ((HashMap) this.c).get((C2229Vl) it.next());
                    c3879eN1.getClass();
                    if (!c3879eN1.equals(c3879eN0) && !c3879eN1.q().isEmpty()) {
                        throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                    }
                }
            }
            try {
                C0622Fz c0622Fz = c3879eN0.Q;
                synchronized (c0622Fz.Y) {
                    c0622Fz.V = null;
                }
                C0622Fz c0622Fz2 = c3879eN0.Q;
                synchronized (c0622Fz2.Y) {
                    c0622Fz2.W = list;
                }
                c3879eN0.o(list2);
                if (interfaceC6289nN0P.f().d.a(EnumC3344cN0.R)) {
                    H(interfaceC6289nN0P);
                }
            } catch (C0310Cz e) {
                throw new IllegalArgumentException(e.getMessage());
            }
        }
    }

    public C7464rl m() {
        String strJ = ((Range) this.b) == null ? " bitrate" : "";
        if (((Integer) this.c) == null) {
            strJ = strJ.concat(" sourceFormat");
        }
        if (((Integer) this.d) == null) {
            strJ = AbstractC3708dj.j(strJ, " source");
        }
        if (((Range) this.e) == null) {
            strJ = AbstractC3708dj.j(strJ, " sampleRate");
        }
        if (((Integer) this.f) == null) {
            strJ = AbstractC3708dj.j(strJ, " channelCount");
        }
        if (strJ.isEmpty()) {
            return new C7464rl((Range) this.b, ((Integer) this.c).intValue(), ((Integer) this.d).intValue(), (Range) this.e, ((Integer) this.f).intValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(strJ));
    }

    public C7468rm n() {
        String strJ = ((SX) this.b) == null ? " surface" : "";
        if (((List) this.c) == null) {
            strJ = strJ.concat(" sharedSurfaces");
        }
        if (((Integer) this.e) == null) {
            strJ = AbstractC3708dj.j(strJ, " surfaceGroupId");
        }
        if (((W30) this.f) == null) {
            strJ = AbstractC3708dj.j(strJ, " dynamicRange");
        }
        if (strJ.isEmpty()) {
            return new C7468rm((SX) this.b, (List) this.c, (String) this.d, ((Integer) this.e).intValue(), (W30) this.f);
        }
        throw new IllegalStateException("Missing required properties:".concat(strJ));
    }

    public void o() {
        WindowManager.LayoutParams layoutParams;
        C9426z5 c9426z5 = (C9426z5) this.d;
        if (c9426z5 == null || (layoutParams = (WindowManager.LayoutParams) this.e) == null) {
            return;
        }
        DisplayMetrics displayMetrics = ((Context) this.b).getResources().getDisplayMetrics();
        layoutParams.x = AbstractC9316yf3.i(layoutParams.x, 0, Math.max(0, displayMetrics.widthPixels - (c9426z5.getCollapsed() ? r(52) : r(240))));
        int i = AbstractC9316yf3.i(layoutParams.y, 0, Math.max(0, displayMetrics.heightPixels - r(52)));
        layoutParams.y = i;
        g = layoutParams.x;
        h = i;
        try {
            ((WindowManager) this.c).updateViewLayout(c9426z5, layoutParams);
        } catch (Exception unused) {
        }
    }

    public C6750p52 q() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        Size size = (Size) this.e;
        surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
        Surface surface = new Surface(surfaceTexture);
        C5946m52 c5946m52E = C5946m52.e((C3695dg1) this.d, size);
        c5946m52E.b.c = 1;
        C0935Iz0 c0935Iz0 = new C0935Iz0(surface);
        this.b = c0935Iz0;
        Z03.a(Z03.h(c0935Iz0.e), new C7131qW2(10, surface, surfaceTexture), AbstractC3162bg3.b());
        c5946m52E.c((C0935Iz0) this.b, W30.d);
        c5946m52E.a(new InterfaceC6214n52() { // from class: cg1
            @Override // defpackage.InterfaceC6214n52
            public final void a() {
                C8890x5 c8890x5 = this.a;
                c8890x5.c = c8890x5.q();
                C8584vx c8584vx = (C8584vx) c8890x5.f;
                if (c8584vx != null) {
                    C0406Dx c0406Dx = c8584vx.O;
                    c0406Dx.getClass();
                    try {
                        if (((Boolean) Kf3.i(new C8584vx(c0406Dx)).P.get()).booleanValue()) {
                            C8890x5 c8890x6 = c0406Dx.e0;
                            c0406Dx.Q.execute(new RunnableC9388yx(c0406Dx, C0406Dx.t(c8890x6), (C6750p52) c8890x6.c, (C3695dg1) c8890x6.d, 0));
                        }
                    } catch (InterruptedException | ExecutionException e) {
                        throw new RuntimeException("Unable to check if MeteringRepeating is attached.", e);
                    }
                }
            }
        });
        return c5946m52E.d();
    }

    public int r(int i) {
        return (int) (i * ((Context) this.b).getResources().getDisplayMetrics().density);
    }

    public int s() {
        int iQ;
        AbstractC3672db3.d();
        Re3.f("The ImageReader is not initialized.", ((C7937tX1) this.d) != null);
        C7937tX1 c7937tX1 = (C7937tX1) this.d;
        synchronized (c7937tX1.O) {
            iQ = c7937tX1.R.q() - c7937tX1.P;
        }
        return iQ;
    }

    public float t(int i, boolean z) {
        Layout layout = (Layout) this.b;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i));
        if (i > lineEnd) {
            i = lineEnd;
        }
        return z ? layout.getPrimaryHorizontal(i) : layout.getSecondaryHorizontal(i);
    }

    public String toString() {
        switch (this.a) {
            case 7:
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.b) + ", mProviderPackage: " + ((String) this.c) + ", mQuery: " + ((String) this.d) + ", mCertificates:");
                int i = 0;
                while (true) {
                    List list = (List) this.e;
                    if (i >= list.size()) {
                        sb.append("}mCertificatesArray: 0");
                        return sb.toString();
                    }
                    sb.append(" [");
                    List list2 = (List) list.get(i);
                    for (int i2 = 0; i2 < list2.size(); i2++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i2), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                    i++;
                }
                break;
            default:
                return super.toString();
        }
    }

    public float u(int i, boolean z, boolean z2) {
        int i2;
        int i3;
        int iA = i;
        if (!z2) {
            return t(i, z);
        }
        Layout layout = (Layout) this.b;
        int i4 = Qg3.i(layout, iA, z2);
        int lineStart = layout.getLineStart(i4);
        int lineEnd = layout.getLineEnd(i4);
        if (iA != lineStart && iA != lineEnd) {
            return t(i, z);
        }
        if (iA == 0 || iA == layout.getText().length()) {
            return t(i, z);
        }
        int iW = w(iA, z2);
        boolean z3 = layout.getParagraphDirection(layout.getLineForOffset(x(iW))) == -1;
        int iA2 = A(lineEnd, lineStart);
        int iX = x(iW);
        int i5 = lineStart - iX;
        int i6 = iA2 - iX;
        Bidi bidiK = k(iW);
        Bidi bidiCreateLineBidi = bidiK != null ? bidiK.createLineBidi(i5, i6) : null;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z || z3 == zIsRtlCharAt) {
                z3 = !z3;
            }
            return iA == lineStart ? z3 : !z3 ? layout.getLineLeft(i4) : layout.getLineRight(i4);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        C8412vI0[] c8412vI0Arr = new C8412vI0[runCount];
        for (int i7 = 0; i7 < runCount; i7++) {
            c8412vI0Arr[i7] = new C8412vI0(bidiCreateLineBidi.getRunStart(i7) + lineStart, bidiCreateLineBidi.getRunLimit(i7) + lineStart, bidiCreateLineBidi.getRunLevel(i7) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i8 = 0; i8 < runCount2; i8++) {
            bArr[i8] = (byte) bidiCreateLineBidi.getRunLevel(i8);
        }
        Bidi.reorderVisually(bArr, 0, c8412vI0Arr, 0, runCount);
        if (iA == lineStart) {
            int i9 = 0;
            while (true) {
                if (i9 >= runCount) {
                    i3 = -1;
                    break;
                }
                if (c8412vI0Arr[i9].a == iA) {
                    i3 = i9;
                    break;
                }
                i9++;
            }
            boolean z4 = (z || z3 == c8412vI0Arr[i3].c) ? !z3 : z3;
            if (i3 == 0 && z4) {
                return layout.getLineLeft(i4);
            }
            if (i3 != runCount - 1 || z4) {
                return z4 ? layout.getPrimaryHorizontal(c8412vI0Arr[i3 - 1].a) : layout.getPrimaryHorizontal(c8412vI0Arr[i3 + 1].a);
            }
            return layout.getLineRight(i4);
        }
        if (iA > iA2) {
            iA = A(iA, lineStart);
        }
        int i10 = 0;
        while (true) {
            if (i10 >= runCount) {
                i2 = -1;
                break;
            }
            if (c8412vI0Arr[i10].b == iA) {
                i2 = i10;
                break;
            }
            i10++;
        }
        boolean z5 = (z || z3 == c8412vI0Arr[i2].c) ? z3 : !z3;
        if (i2 == 0 && z5) {
            return layout.getLineLeft(i4);
        }
        if (i2 != runCount - 1 || z5) {
            return z5 ? layout.getPrimaryHorizontal(c8412vI0Arr[i2 - 1].b) : layout.getPrimaryHorizontal(c8412vI0Arr[i2 + 1].b);
        }
        return layout.getLineRight(i4);
    }

    public C4147fN0 v(InterfaceC6289nN0 interfaceC6289nN0) {
        synchronized (this.b) {
            try {
                for (C4147fN0 c4147fN0 : ((HashMap) this.d).keySet()) {
                    if (interfaceC6289nN0.equals(c4147fN0.P)) {
                        return c4147fN0;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int w(int i, boolean z) {
        ArrayList arrayList = (ArrayList) this.c;
        int iB = AbstractC6820pM.b(arrayList, Integer.valueOf(i));
        int i2 = iB < 0 ? -(iB + 1) : iB + 1;
        if (z && i2 > 0) {
            int i3 = i2 - 1;
            if (i == ((Number) arrayList.get(i3)).intValue()) {
                return i3;
            }
        }
        return i2;
    }

    public int x(int i) {
        if (i == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.c).get(i - 1)).intValue();
    }

    public FA y(C5911ly1 c5911ly1, FA fa, String str, int i, long j) {
        if (c5911ly1 != null) {
            AbstractC9355yo2.m(c5911ly1.O);
            try {
                ((C4888i8) ((BH2) this.c)).c(Je3.a((C7071qH2) c5911ly1.P, (C7338rH2) ((InterfaceC0035Ai0) this.d).a()));
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.e;
        if (fa != null) {
            long j2 = fa.b;
            if (j2 > 0) {
                long j3 = fa.a;
                if (j3 >= 0 && j3 < Math.min(j2, 259200000L)) {
                    long jMin = Math.min(j2, 259200000L) - j3;
                    C7606sH2 c7606sH2 = (C7606sH2) fa.c;
                    String str2 = c7606sH2.h;
                    StringBuilder sbM = AbstractC0094Ax.m("AGENTIC unlock ", str, " -> grace used from=memory age_min=", j3 / 60000);
                    PU1.h(sbM, " left_h=", jMin / 3600000, " kid=");
                    NK.i(i, str2, " attempts=", " ms=", sbM);
                    sbM.append(j);
                    interfaceC0139Bi0.k(sbM.toString());
                    return new FA(new C9214yH2(c7606sH2, 2, j3), Math.min(300000L, AbstractC9316yf3.c(jMin, 1L)), fa.b);
                }
            }
        }
        StringBuilder sbL = AbstractC1329Mu.l("AGENTIC unlock ", i, str, " -> no grace (none) attempts=", " ms=");
        sbL.append(j);
        interfaceC0139Bi0.k(sbL.toString());
        return null;
    }

    public boolean z(InterfaceC6289nN0 interfaceC6289nN0) {
        synchronized (this.b) {
            try {
                C4147fN0 c4147fN0V = v(interfaceC6289nN0);
                if (c4147fN0V == null) {
                    return false;
                }
                Iterator it = ((Set) ((HashMap) this.d).get(c4147fN0V)).iterator();
                while (it.hasNext()) {
                    C3879eN0 c3879eN0 = (C3879eN0) ((HashMap) this.c).get((C2229Vl) it.next());
                    c3879eN0.getClass();
                    if (!c3879eN0.q().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ C8890x5(Object obj, Serializable serializable, Object obj2, Serializable serializable2, Serializable serializable3, int i) {
        this.a = i;
        this.b = obj;
        this.c = serializable;
        this.d = obj2;
        this.e = serializable2;
        this.f = serializable3;
    }

    public C8890x5(Context context) {
        this.a = 0;
        this.b = context;
        this.c = (WindowManager) context.getSystemService("window");
    }

    public C8890x5(Layout layout) {
        this.a = 9;
        this.b = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iK = AbstractC5868ln2.K(((Layout) this.b).getText(), '\n', length, false, 4);
            length = iK < 0 ? ((Layout) this.b).getText().length() : iK + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < ((Layout) this.b).getText().length());
        this.c = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(null);
        }
        this.d = arrayList2;
        this.e = new boolean[((ArrayList) this.c).size()];
        ((ArrayList) this.c).size();
    }

    public C8890x5(C7092qN c7092qN, BN bn) {
        this.a = 14;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (JY jy : c7092qN.c) {
            int i = jy.c;
            boolean z = i == 0;
            int i2 = jy.b;
            C3345cN1 c3345cN1 = jy.a;
            if (z) {
                if (i2 == 2) {
                    hashSet4.add(c3345cN1);
                } else {
                    hashSet.add(c3345cN1);
                }
            } else if (i == 2) {
                hashSet3.add(c3345cN1);
            } else if (i2 == 2) {
                hashSet5.add(c3345cN1);
            } else {
                hashSet2.add(c3345cN1);
            }
        }
        if (!c7092qN.g.isEmpty()) {
            hashSet.add(C3345cN1.a(QM1.class));
        }
        this.b = Collections.unmodifiableSet(hashSet);
        this.c = Collections.unmodifiableSet(hashSet2);
        Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        this.e = Collections.unmodifiableSet(hashSet5);
        this.f = bn;
    }

    public C8890x5(VV0 vv0, WU wu, C7027q71 c7027q71) {
        this.a = 1;
        C3644dV0 c3644dV0 = new C3644dV0();
        this.b = vv0;
        this.c = wu;
        this.d = c3644dV0;
        this.e = c7027q71;
    }

    public C8890x5(C0950Jd c0950Jd, ZA2 za2, List list, GY gy, InterfaceC7175qg0 interfaceC7175qg0) {
        C7518ry1 c7518ry1;
        int i;
        int i2;
        C0950Jd c0950Jd2 = c0950Jd;
        this.a = 12;
        this.b = c0950Jd2;
        this.c = list;
        this.d = AbstractC3969eh3.a(new C8262uj1(this, 1));
        this.e = AbstractC3969eh3.a(new C8262uj1(this, 0));
        C0950Jd c0950Jd3 = AbstractC1054Kd.a;
        int length = c0950Jd2.O.length();
        List list2 = c0950Jd2.Q;
        list2 = list2 == null ? Q50.O : list2;
        ArrayList arrayList = new ArrayList();
        int size = list2.size();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            c7518ry1 = za2.b;
            if (i3 >= size) {
                break;
            }
            C0846Id c0846Id = (C0846Id) list2.get(i3);
            C7518ry1 c7518ry2 = (C7518ry1) c0846Id.a;
            int i5 = c0846Id.b;
            if (i5 != i4) {
                arrayList.add(new C0846Id(c7518ry1, i4, i5));
            }
            C7518ry1 c7518ry1A = c7518ry1.a(c7518ry2);
            int i6 = c0846Id.c;
            arrayList.add(new C0846Id(c7518ry1A, i5, i6));
            i3++;
            i4 = i6;
        }
        if (i4 != length) {
            arrayList.add(new C0846Id(c7518ry1, i4, length));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C0846Id(c7518ry1, 0, 0));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        int i7 = 0;
        while (i7 < size2) {
            C0846Id c0846Id2 = (C0846Id) arrayList.get(i7);
            int i8 = c0846Id2.b;
            int i9 = c0846Id2.c;
            String strSubstring = i8 != i9 ? c0950Jd2.O.substring(i8, i9) : "";
            C0950Jd c0950Jd4 = new C0950Jd(strSubstring, AbstractC1054Kd.b(c0950Jd2, i8, i9), null, null);
            C7518ry1 c7518ry3 = (C7518ry1) c0846Id2.a;
            if (C0833Hz2.a(c7518ry3.b, Integer.MIN_VALUE)) {
                c7518ry3 = new C7518ry1(c7518ry3.a, c7518ry1.b, c7518ry3.c, c7518ry3.d, c7518ry3.e, c7518ry3.f, c7518ry3.g, c7518ry3.h, c7518ry3.i);
            }
            ZA2 za3 = new ZA2(za2.a, c7518ry1.a(c7518ry3));
            List listB = c0950Jd4.b();
            List list3 = (List) this.c;
            ArrayList arrayList3 = new ArrayList(list3.size());
            int size3 = list3.size();
            int i10 = 0;
            while (true) {
                i = c0846Id2.b;
                if (i10 >= size3) {
                    break;
                }
                Object obj = list3.get(i10);
                C0846Id c0846Id3 = (C0846Id) obj;
                int i11 = i9;
                if (AbstractC1054Kd.c(i, i11, c0846Id3.b, c0846Id3.c)) {
                    arrayList3.add(obj);
                }
                i10++;
                i9 = i11;
            }
            int i12 = i9;
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int size4 = arrayList3.size();
            for (int i13 = 0; i13 < size4; i13++) {
                C0846Id c0846Id4 = (C0846Id) arrayList3.get(i13);
                int i14 = c0846Id4.b;
                if (i <= i14 && (i2 = c0846Id4.c) <= i12) {
                    arrayList4.add(new C0846Id(c0846Id4.a, i14 - i, i2 - i));
                } else {
                    throw new IllegalArgumentException("placeholder can not overlap with paragraph.".toString());
                }
            }
            C6715oy1 c6715oy1 = new C6715oy1(new C1357Nb(strSubstring, za3, listB, arrayList4, interfaceC7175qg0, gy), i, i12);
            ArrayList arrayList5 = arrayList2;
            arrayList5.add(c6715oy1);
            i7++;
            size2 = size2;
            arrayList2 = arrayList5;
            arrayList = arrayList;
            c0950Jd2 = c0950Jd;
        }
        this.f = arrayList2;
    }

    public C8890x5(String str, String str2, String str3, List list) {
        this.a = 7;
        str.getClass();
        this.b = str;
        str2.getClass();
        this.c = str2;
        this.d = str3;
        list.getClass();
        this.e = list;
        this.f = AbstractC1258Mc0.k(str, "-", str2, "-", str3);
    }

    public C8890x5(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = 15;
        this.e = new ArrayDeque();
        this.b = sharedPreferences;
        this.c = "topic_operation_queue";
        this.d = ",";
        this.f = scheduledThreadPoolExecutor;
    }

    public C8890x5(Context context, VO1 vo1, P63 p63) {
        this.a = 13;
        this.b = AbstractC7864tF0.e(context);
        this.c = vo1;
        this.d = p63;
    }

    public C8890x5(C6762p8 c6762p8, C4888i8 c4888i8, E0 e0) {
        this.a = 16;
        G1 g1 = G1.f0;
        IF2 if2 = IF2.T;
        this.b = c6762p8;
        this.c = c4888i8;
        this.d = e0;
        this.f = if2;
        this.e = g1;
    }

    public C8890x5(int i) {
        this.a = i;
        switch (i) {
            case 10:
                this.b = new Object();
                this.c = new HashMap();
                this.d = new HashMap();
                this.e = new ArrayDeque();
                break;
            default:
                this.b = new HashSet();
                this.c = null;
                break;
        }
    }

    public C8890x5(C9124xy c9124xy, C6723p00 c6723p00, C8584vx c8584vx) {
        Size size;
        this.a = 11;
        C5876lp2 c5876lp2 = new C5876lp2();
        this.d = new C3695dg1();
        this.f = c8584vx;
        Size[] sizeArrJ = c9124xy.b().j(34);
        if (sizeArrJ == null) {
            size = new Size(0, 0);
        } else {
            if (c5876lp2.a != null && "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL)) {
                ArrayList arrayList = new ArrayList();
                for (Size size2 : sizeArrJ) {
                    if (C5876lp2.c.compare(size2, C5876lp2.b) >= 0) {
                        arrayList.add(size2);
                    }
                }
                sizeArrJ = (Size[]) arrayList.toArray(new Size[0]);
            }
            List listAsList = Arrays.asList(sizeArrJ);
            Collections.sort(listAsList, new C6876pa(5));
            Size sizeE = c6723p00.e();
            long jMin = Math.min(((long) sizeE.getWidth()) * ((long) sizeE.getHeight()), 307200L);
            int length = sizeArrJ.length;
            Size size3 = null;
            int i = 0;
            while (i < length) {
                Size size4 = sizeArrJ[i];
                long width = ((long) size4.getWidth()) * ((long) size4.getHeight());
                if (width == jMin) {
                    size = size4;
                } else if (width <= jMin) {
                    i++;
                    size3 = size4;
                } else if (size3 != null) {
                    size = size3;
                }
            }
            size = (Size) listAsList.get(0);
        }
        this.e = size;
        Objects.toString(size);
        this.c = q();
    }
}
