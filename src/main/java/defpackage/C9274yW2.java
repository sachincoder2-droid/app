package defpackage;

import android.database.Cursor;
import androidx.compose.material3.internal.a;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;

/* JADX INFO: renamed from: yW2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9274yW2 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Object m;
    public final Object n;

    public C9274yW2(WorkDatabase workDatabase) {
        this.a = workDatabase;
        this.b = new MY(workDatabase, 5);
        new C6688or2(workDatabase, 12);
        this.c = new C6688or2(workDatabase, 13);
        this.d = new C6688or2(workDatabase, 14);
        this.e = new C6688or2(workDatabase, 15);
        this.f = new C6688or2(workDatabase, 16);
        this.g = new C6688or2(workDatabase, 17);
        this.h = new C6688or2(workDatabase, 18);
        this.i = new C6688or2(workDatabase, 19);
        this.j = new C6688or2(workDatabase, 4);
        new C6688or2(workDatabase, 5);
        this.k = new C6688or2(workDatabase, 6);
        this.l = new C6688or2(workDatabase, 7);
        this.m = new C6688or2(workDatabase, 8);
        new C6688or2(workDatabase, 9);
        new C6688or2(workDatabase, 10);
        this.n = new C6688or2(workDatabase, 11);
    }

    public Object A(float f, InterfaceC4174fU interfaceC4174fU) {
        Object value = ((C9126xy1) this.g).getValue();
        Object objC = c(s(), f, value);
        boolean zBooleanValue = ((Boolean) ((InterfaceC0139Bi0) this.d).k(objC)).booleanValue();
        UG2 ug2 = UG2.a;
        XU xu = XU.O;
        if (zBooleanValue) {
            Object objB = a.b(this, objC, f, interfaceC4174fU);
            return objB == xu ? objB : ug2;
        }
        Object objB2 = a.b(this, value, f, interfaceC4174fU);
        return objB2 == xu ? objB2 : ug2;
    }

    public void B(IU0 iu0, Object obj) {
        if (AbstractC2894ag3.b(f(), iu0)) {
            return;
        }
        ((C9126xy1) this.m).setValue(iu0);
        C0772Hk1 c0772Hk1 = ((C8388vC0) this.e).b;
        boolean zE = c0772Hk1.e(null);
        if (zE) {
            try {
                D9 d9 = (D9) this.n;
                float fD = f().d(obj);
                if (!Float.isNaN(fD)) {
                    D9.a(d9, fD);
                    v(null);
                }
                u(obj);
                c0772Hk1.f(null);
            } catch (Throwable th) {
                c0772Hk1.f(null);
                throw th;
            }
        }
        if (zE) {
            return;
        }
        v(obj);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(EnumC8802wk1 enumC8802wk1, E9 e9, InterfaceC4174fU interfaceC4174fU) {
        C9178y9 c9178y9;
        Throwable th;
        C9274yW2 c9274yW2;
        Object objA;
        Object objA2;
        if (interfaceC4174fU instanceof C9178y9) {
            c9178y9 = (C9178y9) interfaceC4174fU;
            int i = c9178y9.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9178y9.U = i - Integer.MIN_VALUE;
            } else {
                c9178y9 = new C9178y9(this, interfaceC4174fU);
            }
        } else {
            c9178y9 = new C9178y9(this, interfaceC4174fU);
        }
        Object obj = c9178y9.S;
        XU xu = XU.O;
        int i2 = c9178y9.U;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c9274yW2 = c9178y9.R;
            try {
                Gg3.i(obj);
                IU0 iu0F = c9274yW2.f();
                C8054ty1 c8054ty1 = (C8054ty1) c9274yW2.j;
                objA2 = iu0F.a(c8054ty1.h());
                if (objA2 != null && Math.abs(c8054ty1.h() - c9274yW2.f().d(objA2)) <= 0.5f && ((Boolean) ((InterfaceC0139Bi0) c9274yW2.d).k(objA2)).booleanValue()) {
                    c9274yW2.u(objA2);
                }
                return UG2.a;
            } catch (Throwable th2) {
                th = th2;
                IU0 iu0F2 = c9274yW2.f();
                C8054ty1 c8054ty2 = (C8054ty1) c9274yW2.j;
                objA = iu0F2.a(c8054ty2.h());
                if (objA != null) {
                    c9274yW2.u(objA);
                }
                throw th;
            }
        }
        Gg3.i(obj);
        try {
            C8388vC0 c8388vC0 = (C8388vC0) this.e;
            try {
                C4883i7 c4883i7 = new C4883i7(this, e9, null, 2);
                c9178y9.R = this;
                c9178y9.U = 1;
                try {
                    c8388vC0.getClass();
                    if (AbstractC8746wY2.h(new C8120uC0(enumC8802wk1, c8388vC0, c4883i7, null), c9178y9) == xu) {
                        return xu;
                    }
                    c9274yW2 = this;
                    IU0 iu0F3 = c9274yW2.f();
                    C8054ty1 c8054ty3 = (C8054ty1) c9274yW2.j;
                    objA2 = iu0F3.a(c8054ty3.h());
                    if (objA2 != null) {
                        c9274yW2.u(objA2);
                    }
                    return UG2.a;
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    c9274yW2 = this;
                    IU0 iu0F4 = c9274yW2.f();
                    C8054ty1 c8054ty4 = (C8054ty1) c9274yW2.j;
                    objA = iu0F4.a(c8054ty4.h());
                    if (objA != null && Math.abs(c8054ty4.h() - c9274yW2.f().d(objA)) <= 0.5f && ((Boolean) ((InterfaceC0139Bi0) c9274yW2.d).k(objA)).booleanValue()) {
                        c9274yW2.u(objA);
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                c9274yW2 = this;
                IU0 iu0F5 = c9274yW2.f();
                C8054ty1 c8054ty5 = (C8054ty1) c9274yW2.j;
                objA = iu0F5.a(c8054ty5.h());
                if (objA != null) {
                    c9274yW2.u(objA);
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public Object b(Object obj, EnumC8802wk1 enumC8802wk1, InterfaceC0763Hi0 interfaceC0763Hi0, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        B9 b9;
        C9274yW2 c9274yW2;
        Object objA;
        Object objA2;
        if (interfaceC4174fU instanceof B9) {
            b9 = (B9) interfaceC4174fU;
            int i = b9.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                b9.U = i - Integer.MIN_VALUE;
            } else {
                b9 = new B9(this, interfaceC4174fU);
            }
        } else {
            b9 = new B9(this, interfaceC4174fU);
        }
        B9 b10 = b9;
        Object obj2 = b10.S;
        XU xu = XU.O;
        int i2 = b10.U;
        InterfaceC4174fU interfaceC4174fU2 = null;
        if (i2 == 0) {
            Gg3.i(obj2);
            if (f().a.containsKey(obj)) {
                try {
                    C8388vC0 c8388vC0 = (C8388vC0) this.e;
                    C4 c4 = new C4(this, obj, interfaceC0763Hi0, interfaceC4174fU2, 1);
                    b10.R = this;
                    b10.U = 1;
                    c8388vC0.getClass();
                    if (AbstractC8746wY2.h(new C8120uC0(enumC8802wk1, c8388vC0, c4, null), b10) == xu) {
                        return xu;
                    }
                    c9274yW2 = this;
                    c9274yW2.v(null);
                    IU0 iu0F = c9274yW2.f();
                    C8054ty1 c8054ty1 = (C8054ty1) c9274yW2.j;
                    objA2 = iu0F.a(c8054ty1.h());
                    if (objA2 != null) {
                        c9274yW2.u(objA2);
                    }
                } catch (Throwable th) {
                    th = th;
                    c9274yW2 = this;
                    c9274yW2.v(null);
                    IU0 iu0F2 = c9274yW2.f();
                    C8054ty1 c8054ty2 = (C8054ty1) c9274yW2.j;
                    objA = iu0F2.a(c8054ty2.h());
                    if (objA != null) {
                        c9274yW2.u(objA);
                    }
                    throw th;
                }
            } else {
                u(obj);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c9274yW2 = b10.R;
            try {
                Gg3.i(obj2);
                c9274yW2.v(null);
                IU0 iu0F3 = c9274yW2.f();
                C8054ty1 c8054ty3 = (C8054ty1) c9274yW2.j;
                objA2 = iu0F3.a(c8054ty3.h());
                if (objA2 != null && Math.abs(c8054ty3.h() - c9274yW2.f().d(objA2)) <= 0.5f && ((Boolean) ((InterfaceC0139Bi0) c9274yW2.d).k(objA2)).booleanValue()) {
                    c9274yW2.u(objA2);
                }
            } catch (Throwable th2) {
                th = th2;
                c9274yW2.v(null);
                IU0 iu0F4 = c9274yW2.f();
                C8054ty1 c8054ty4 = (C8054ty1) c9274yW2.j;
                objA = iu0F4.a(c8054ty4.h());
                if (objA != null && Math.abs(c8054ty4.h() - c9274yW2.f().d(objA)) <= 0.5f && ((Boolean) ((InterfaceC0139Bi0) c9274yW2.d).k(objA)).booleanValue()) {
                    c9274yW2.u(objA);
                }
                throw th;
            }
        }
        return UG2.a;
    }

    public Object c(float f, float f2, Object obj) {
        Object objB;
        IU0 iu0F = f();
        float fD = iu0F.d(obj);
        float fFloatValue = ((Number) ((InterfaceC0035Ai0) this.b).a()).floatValue();
        if (fD == f || Float.isNaN(fD)) {
            return obj;
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.a;
        if (fD < f) {
            if (f2 >= fFloatValue) {
                return iu0F.b(f, true);
            }
            objB = iu0F.b(f, true);
            if (f < Math.abs(Math.abs(((Number) interfaceC0139Bi0.k(Float.valueOf(Math.abs(iu0F.d(objB) - fD)))).floatValue()) + fD)) {
                return obj;
            }
        } else {
            if (f2 <= (-fFloatValue)) {
                return iu0F.b(f, false);
            }
            objB = iu0F.b(f, false);
            float fAbs = Math.abs(fD - Math.abs(((Number) interfaceC0139Bi0.k(Float.valueOf(Math.abs(fD - iu0F.d(objB))))).floatValue()));
            if (f < 0.0f) {
                if (Math.abs(f) < fAbs) {
                    return obj;
                }
            } else if (f > fAbs) {
                return obj;
            }
        }
        return objB;
    }

    public void d(String str) {
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        C6688or2 c6688or2 = (C6688or2) this.c;
        C9323yh0 c9323yh0A = c6688or2.a();
        if (str == null) {
            c9323yh0A.A(1);
        } else {
            c9323yh0A.q(1, str);
        }
        workDatabase.c();
        try {
            c9323yh0A.d();
            workDatabase.p();
        } finally {
            workDatabase.k();
            c6688or2.e(c9323yh0A);
        }
    }

    public ArrayList e() throws Throwable {
        DW1 dw1;
        DW1 dw1G = DW1.g(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        dw1G.b0(1, 200);
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(dw1G, null);
        try {
            int iE = AbstractC9137y03.e(cursorN, "id");
            int iE2 = AbstractC9137y03.e(cursorN, "state");
            int iE3 = AbstractC9137y03.e(cursorN, "worker_class_name");
            int iE4 = AbstractC9137y03.e(cursorN, "input_merger_class_name");
            int iE5 = AbstractC9137y03.e(cursorN, "input");
            int iE6 = AbstractC9137y03.e(cursorN, "output");
            int iE7 = AbstractC9137y03.e(cursorN, "initial_delay");
            int iE8 = AbstractC9137y03.e(cursorN, "interval_duration");
            int iE9 = AbstractC9137y03.e(cursorN, "flex_duration");
            int iE10 = AbstractC9137y03.e(cursorN, "run_attempt_count");
            int iE11 = AbstractC9137y03.e(cursorN, "backoff_policy");
            int iE12 = AbstractC9137y03.e(cursorN, "backoff_delay_duration");
            int iE13 = AbstractC9137y03.e(cursorN, "last_enqueue_time");
            int iE14 = AbstractC9137y03.e(cursorN, "minimum_retention_duration");
            dw1 = dw1G;
            try {
                int iE15 = AbstractC9137y03.e(cursorN, "schedule_requested_at");
                int iE16 = AbstractC9137y03.e(cursorN, "run_in_foreground");
                int iE17 = AbstractC9137y03.e(cursorN, "out_of_quota_policy");
                int iE18 = AbstractC9137y03.e(cursorN, "period_count");
                int iE19 = AbstractC9137y03.e(cursorN, "generation");
                int iE20 = AbstractC9137y03.e(cursorN, "next_schedule_time_override");
                int iE21 = AbstractC9137y03.e(cursorN, "next_schedule_time_override_generation");
                int iE22 = AbstractC9137y03.e(cursorN, "stop_reason");
                int iE23 = AbstractC9137y03.e(cursorN, "required_network_type");
                int iE24 = AbstractC9137y03.e(cursorN, "requires_charging");
                int iE25 = AbstractC9137y03.e(cursorN, "requires_device_idle");
                int iE26 = AbstractC9137y03.e(cursorN, "requires_battery_not_low");
                int iE27 = AbstractC9137y03.e(cursorN, "requires_storage_not_low");
                int iE28 = AbstractC9137y03.e(cursorN, "trigger_content_update_delay");
                int iE29 = AbstractC9137y03.e(cursorN, "trigger_max_content_delay");
                int iE30 = AbstractC9137y03.e(cursorN, "content_uri_triggers");
                int i = iE14;
                ArrayList arrayList = new ArrayList(cursorN.getCount());
                while (cursorN.moveToNext()) {
                    String string = cursorN.isNull(iE) ? null : cursorN.getString(iE);
                    int iJ = Ng3.j(cursorN.getInt(iE2));
                    String string2 = cursorN.isNull(iE3) ? null : cursorN.getString(iE3);
                    String string3 = cursorN.isNull(iE4) ? null : cursorN.getString(iE4);
                    C4182fW c4182fWA = C4182fW.a(cursorN.isNull(iE5) ? null : cursorN.getBlob(iE5));
                    C4182fW c4182fWA2 = C4182fW.a(cursorN.isNull(iE6) ? null : cursorN.getBlob(iE6));
                    long j = cursorN.getLong(iE7);
                    long j2 = cursorN.getLong(iE8);
                    long j3 = cursorN.getLong(iE9);
                    int i2 = cursorN.getInt(iE10);
                    int iG = Ng3.g(cursorN.getInt(iE11));
                    long j4 = cursorN.getLong(iE12);
                    long j5 = cursorN.getLong(iE13);
                    int i3 = i;
                    long j6 = cursorN.getLong(i3);
                    int i4 = iE;
                    int i5 = iE15;
                    long j7 = cursorN.getLong(i5);
                    iE15 = i5;
                    iE16 = iE16;
                    boolean z = cursorN.getInt(iE16) != 0;
                    int i6 = Ng3.i(cursorN.getInt(iE17));
                    iE17 = iE17;
                    int i7 = iE18;
                    int i8 = cursorN.getInt(i7);
                    iE18 = i7;
                    int i9 = iE19;
                    int i10 = cursorN.getInt(i9);
                    iE19 = i9;
                    int i11 = iE20;
                    long j8 = cursorN.getLong(i11);
                    iE20 = i11;
                    int i12 = iE21;
                    int i13 = cursorN.getInt(i12);
                    iE21 = i12;
                    int i14 = iE22;
                    int i15 = cursorN.getInt(i14);
                    iE22 = i14;
                    int i16 = iE23;
                    int iH = Ng3.h(cursorN.getInt(i16));
                    iE23 = i16;
                    iE24 = iE24;
                    boolean z2 = cursorN.getInt(iE24) != 0;
                    boolean z3 = cursorN.getInt(iE25) != 0;
                    boolean z4 = cursorN.getInt(iE26) != 0;
                    boolean z5 = cursorN.getInt(iE27) != 0;
                    long j9 = cursorN.getLong(iE28);
                    iE28 = iE28;
                    int i17 = iE29;
                    long j10 = cursorN.getLong(i17);
                    iE29 = i17;
                    int i18 = iE30;
                    iE30 = i18;
                    arrayList.add(new C9006xW2(string, iJ, string2, string3, c4182fWA, c4182fWA2, j, j2, j3, new C5504kS(iH, z2, z3, z4, z5, j9, j10, Ng3.c(cursorN.isNull(i18) ? null : cursorN.getBlob(i18))), i2, iG, j4, j5, j6, j7, z, i6, i8, i10, j8, i13, i15));
                    iE = i4;
                    i = i3;
                }
                cursorN.close();
                dw1.m();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorN.close();
                dw1.m();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            dw1 = dw1G;
        }
    }

    public IU0 f() {
        return (IU0) ((C9126xy1) this.m).getValue();
    }

    public ArrayList g(int i) throws Throwable {
        DW1 dw1;
        DW1 dw1G = DW1.g(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
        dw1G.b0(1, i);
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(dw1G, null);
        try {
            int iE = AbstractC9137y03.e(cursorN, "id");
            int iE2 = AbstractC9137y03.e(cursorN, "state");
            int iE3 = AbstractC9137y03.e(cursorN, "worker_class_name");
            int iE4 = AbstractC9137y03.e(cursorN, "input_merger_class_name");
            int iE5 = AbstractC9137y03.e(cursorN, "input");
            int iE6 = AbstractC9137y03.e(cursorN, "output");
            int iE7 = AbstractC9137y03.e(cursorN, "initial_delay");
            int iE8 = AbstractC9137y03.e(cursorN, "interval_duration");
            int iE9 = AbstractC9137y03.e(cursorN, "flex_duration");
            int iE10 = AbstractC9137y03.e(cursorN, "run_attempt_count");
            int iE11 = AbstractC9137y03.e(cursorN, "backoff_policy");
            int iE12 = AbstractC9137y03.e(cursorN, "backoff_delay_duration");
            int iE13 = AbstractC9137y03.e(cursorN, "last_enqueue_time");
            int iE14 = AbstractC9137y03.e(cursorN, "minimum_retention_duration");
            dw1 = dw1G;
            try {
                int iE15 = AbstractC9137y03.e(cursorN, "schedule_requested_at");
                int iE16 = AbstractC9137y03.e(cursorN, "run_in_foreground");
                int iE17 = AbstractC9137y03.e(cursorN, "out_of_quota_policy");
                int iE18 = AbstractC9137y03.e(cursorN, "period_count");
                int iE19 = AbstractC9137y03.e(cursorN, "generation");
                int iE20 = AbstractC9137y03.e(cursorN, "next_schedule_time_override");
                int iE21 = AbstractC9137y03.e(cursorN, "next_schedule_time_override_generation");
                int iE22 = AbstractC9137y03.e(cursorN, "stop_reason");
                int iE23 = AbstractC9137y03.e(cursorN, "required_network_type");
                int iE24 = AbstractC9137y03.e(cursorN, "requires_charging");
                int iE25 = AbstractC9137y03.e(cursorN, "requires_device_idle");
                int iE26 = AbstractC9137y03.e(cursorN, "requires_battery_not_low");
                int iE27 = AbstractC9137y03.e(cursorN, "requires_storage_not_low");
                int iE28 = AbstractC9137y03.e(cursorN, "trigger_content_update_delay");
                int iE29 = AbstractC9137y03.e(cursorN, "trigger_max_content_delay");
                int iE30 = AbstractC9137y03.e(cursorN, "content_uri_triggers");
                int i2 = iE14;
                ArrayList arrayList = new ArrayList(cursorN.getCount());
                while (cursorN.moveToNext()) {
                    String string = cursorN.isNull(iE) ? null : cursorN.getString(iE);
                    int iJ = Ng3.j(cursorN.getInt(iE2));
                    String string2 = cursorN.isNull(iE3) ? null : cursorN.getString(iE3);
                    String string3 = cursorN.isNull(iE4) ? null : cursorN.getString(iE4);
                    C4182fW c4182fWA = C4182fW.a(cursorN.isNull(iE5) ? null : cursorN.getBlob(iE5));
                    C4182fW c4182fWA2 = C4182fW.a(cursorN.isNull(iE6) ? null : cursorN.getBlob(iE6));
                    long j = cursorN.getLong(iE7);
                    long j2 = cursorN.getLong(iE8);
                    long j3 = cursorN.getLong(iE9);
                    int i3 = cursorN.getInt(iE10);
                    int iG = Ng3.g(cursorN.getInt(iE11));
                    long j4 = cursorN.getLong(iE12);
                    long j5 = cursorN.getLong(iE13);
                    int i4 = i2;
                    long j6 = cursorN.getLong(i4);
                    int i5 = iE;
                    int i6 = iE15;
                    long j7 = cursorN.getLong(i6);
                    iE15 = i6;
                    iE16 = iE16;
                    boolean z = cursorN.getInt(iE16) != 0;
                    int i7 = Ng3.i(cursorN.getInt(iE17));
                    iE17 = iE17;
                    int i8 = iE18;
                    int i9 = cursorN.getInt(i8);
                    iE18 = i8;
                    int i10 = iE19;
                    int i11 = cursorN.getInt(i10);
                    iE19 = i10;
                    int i12 = iE20;
                    long j8 = cursorN.getLong(i12);
                    iE20 = i12;
                    int i13 = iE21;
                    int i14 = cursorN.getInt(i13);
                    iE21 = i13;
                    int i15 = iE22;
                    int i16 = cursorN.getInt(i15);
                    iE22 = i15;
                    int i17 = iE23;
                    int iH = Ng3.h(cursorN.getInt(i17));
                    iE23 = i17;
                    iE24 = iE24;
                    boolean z2 = cursorN.getInt(iE24) != 0;
                    boolean z3 = cursorN.getInt(iE25) != 0;
                    boolean z4 = cursorN.getInt(iE26) != 0;
                    boolean z5 = cursorN.getInt(iE27) != 0;
                    long j9 = cursorN.getLong(iE28);
                    iE28 = iE28;
                    int i18 = iE29;
                    long j10 = cursorN.getLong(i18);
                    iE29 = i18;
                    int i19 = iE30;
                    iE30 = i19;
                    arrayList.add(new C9006xW2(string, iJ, string2, string3, c4182fWA, c4182fWA2, j, j2, j3, new C5504kS(iH, z2, z3, z4, z5, j9, j10, Ng3.c(cursorN.isNull(i19) ? null : cursorN.getBlob(i19))), i3, iG, j4, j5, j6, j7, z, i7, i9, i11, j8, i14, i16));
                    iE = i5;
                    i2 = i4;
                }
                cursorN.close();
                dw1.m();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorN.close();
                dw1.m();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            dw1 = dw1G;
        }
    }

    public ArrayList h() throws Throwable {
        DW1 dw1;
        DW1 dw1G = DW1.g(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(dw1G, null);
        try {
            int iE = AbstractC9137y03.e(cursorN, "id");
            int iE2 = AbstractC9137y03.e(cursorN, "state");
            int iE3 = AbstractC9137y03.e(cursorN, "worker_class_name");
            int iE4 = AbstractC9137y03.e(cursorN, "input_merger_class_name");
            int iE5 = AbstractC9137y03.e(cursorN, "input");
            int iE6 = AbstractC9137y03.e(cursorN, "output");
            int iE7 = AbstractC9137y03.e(cursorN, "initial_delay");
            int iE8 = AbstractC9137y03.e(cursorN, "interval_duration");
            int iE9 = AbstractC9137y03.e(cursorN, "flex_duration");
            int iE10 = AbstractC9137y03.e(cursorN, "run_attempt_count");
            int iE11 = AbstractC9137y03.e(cursorN, "backoff_policy");
            int iE12 = AbstractC9137y03.e(cursorN, "backoff_delay_duration");
            int iE13 = AbstractC9137y03.e(cursorN, "last_enqueue_time");
            int iE14 = AbstractC9137y03.e(cursorN, "minimum_retention_duration");
            dw1 = dw1G;
            try {
                int iE15 = AbstractC9137y03.e(cursorN, "schedule_requested_at");
                int iE16 = AbstractC9137y03.e(cursorN, "run_in_foreground");
                int iE17 = AbstractC9137y03.e(cursorN, "out_of_quota_policy");
                int iE18 = AbstractC9137y03.e(cursorN, "period_count");
                int iE19 = AbstractC9137y03.e(cursorN, "generation");
                int iE20 = AbstractC9137y03.e(cursorN, "next_schedule_time_override");
                int iE21 = AbstractC9137y03.e(cursorN, "next_schedule_time_override_generation");
                int iE22 = AbstractC9137y03.e(cursorN, "stop_reason");
                int iE23 = AbstractC9137y03.e(cursorN, "required_network_type");
                int iE24 = AbstractC9137y03.e(cursorN, "requires_charging");
                int iE25 = AbstractC9137y03.e(cursorN, "requires_device_idle");
                int iE26 = AbstractC9137y03.e(cursorN, "requires_battery_not_low");
                int iE27 = AbstractC9137y03.e(cursorN, "requires_storage_not_low");
                int iE28 = AbstractC9137y03.e(cursorN, "trigger_content_update_delay");
                int iE29 = AbstractC9137y03.e(cursorN, "trigger_max_content_delay");
                int iE30 = AbstractC9137y03.e(cursorN, "content_uri_triggers");
                int i = iE14;
                ArrayList arrayList = new ArrayList(cursorN.getCount());
                while (cursorN.moveToNext()) {
                    String string = cursorN.isNull(iE) ? null : cursorN.getString(iE);
                    int iJ = Ng3.j(cursorN.getInt(iE2));
                    String string2 = cursorN.isNull(iE3) ? null : cursorN.getString(iE3);
                    String string3 = cursorN.isNull(iE4) ? null : cursorN.getString(iE4);
                    C4182fW c4182fWA = C4182fW.a(cursorN.isNull(iE5) ? null : cursorN.getBlob(iE5));
                    C4182fW c4182fWA2 = C4182fW.a(cursorN.isNull(iE6) ? null : cursorN.getBlob(iE6));
                    long j = cursorN.getLong(iE7);
                    long j2 = cursorN.getLong(iE8);
                    long j3 = cursorN.getLong(iE9);
                    int i2 = cursorN.getInt(iE10);
                    int iG = Ng3.g(cursorN.getInt(iE11));
                    long j4 = cursorN.getLong(iE12);
                    long j5 = cursorN.getLong(iE13);
                    int i3 = i;
                    long j6 = cursorN.getLong(i3);
                    int i4 = iE;
                    int i5 = iE15;
                    long j7 = cursorN.getLong(i5);
                    iE15 = i5;
                    iE16 = iE16;
                    boolean z = cursorN.getInt(iE16) != 0;
                    int i6 = Ng3.i(cursorN.getInt(iE17));
                    iE17 = iE17;
                    int i7 = iE18;
                    int i8 = cursorN.getInt(i7);
                    iE18 = i7;
                    int i9 = iE19;
                    int i10 = cursorN.getInt(i9);
                    iE19 = i9;
                    int i11 = iE20;
                    long j8 = cursorN.getLong(i11);
                    iE20 = i11;
                    int i12 = iE21;
                    int i13 = cursorN.getInt(i12);
                    iE21 = i12;
                    int i14 = iE22;
                    int i15 = cursorN.getInt(i14);
                    iE22 = i14;
                    int i16 = iE23;
                    int iH = Ng3.h(cursorN.getInt(i16));
                    iE23 = i16;
                    iE24 = iE24;
                    boolean z2 = cursorN.getInt(iE24) != 0;
                    boolean z3 = cursorN.getInt(iE25) != 0;
                    boolean z4 = cursorN.getInt(iE26) != 0;
                    boolean z5 = cursorN.getInt(iE27) != 0;
                    long j9 = cursorN.getLong(iE28);
                    iE28 = iE28;
                    int i17 = iE29;
                    long j10 = cursorN.getLong(i17);
                    iE29 = i17;
                    int i18 = iE30;
                    iE30 = i18;
                    arrayList.add(new C9006xW2(string, iJ, string2, string3, c4182fWA, c4182fWA2, j, j2, j3, new C5504kS(iH, z2, z3, z4, z5, j9, j10, Ng3.c(cursorN.isNull(i18) ? null : cursorN.getBlob(i18))), i2, iG, j4, j5, j6, j7, z, i6, i8, i10, j8, i13, i15));
                    iE = i4;
                    i = i3;
                }
                cursorN.close();
                dw1.m();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorN.close();
                dw1.m();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            dw1 = dw1G;
        }
    }

    public float i() {
        return ((C8054ty1) this.j).h();
    }

    public ArrayList j() throws Throwable {
        DW1 dw1;
        DW1 dw1G = DW1.g(0, "SELECT * FROM workspec WHERE state=1");
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(dw1G, null);
        try {
            int iE = AbstractC9137y03.e(cursorN, "id");
            int iE2 = AbstractC9137y03.e(cursorN, "state");
            int iE3 = AbstractC9137y03.e(cursorN, "worker_class_name");
            int iE4 = AbstractC9137y03.e(cursorN, "input_merger_class_name");
            int iE5 = AbstractC9137y03.e(cursorN, "input");
            int iE6 = AbstractC9137y03.e(cursorN, "output");
            int iE7 = AbstractC9137y03.e(cursorN, "initial_delay");
            int iE8 = AbstractC9137y03.e(cursorN, "interval_duration");
            int iE9 = AbstractC9137y03.e(cursorN, "flex_duration");
            int iE10 = AbstractC9137y03.e(cursorN, "run_attempt_count");
            int iE11 = AbstractC9137y03.e(cursorN, "backoff_policy");
            int iE12 = AbstractC9137y03.e(cursorN, "backoff_delay_duration");
            int iE13 = AbstractC9137y03.e(cursorN, "last_enqueue_time");
            int iE14 = AbstractC9137y03.e(cursorN, "minimum_retention_duration");
            dw1 = dw1G;
            try {
                int iE15 = AbstractC9137y03.e(cursorN, "schedule_requested_at");
                int iE16 = AbstractC9137y03.e(cursorN, "run_in_foreground");
                int iE17 = AbstractC9137y03.e(cursorN, "out_of_quota_policy");
                int iE18 = AbstractC9137y03.e(cursorN, "period_count");
                int iE19 = AbstractC9137y03.e(cursorN, "generation");
                int iE20 = AbstractC9137y03.e(cursorN, "next_schedule_time_override");
                int iE21 = AbstractC9137y03.e(cursorN, "next_schedule_time_override_generation");
                int iE22 = AbstractC9137y03.e(cursorN, "stop_reason");
                int iE23 = AbstractC9137y03.e(cursorN, "required_network_type");
                int iE24 = AbstractC9137y03.e(cursorN, "requires_charging");
                int iE25 = AbstractC9137y03.e(cursorN, "requires_device_idle");
                int iE26 = AbstractC9137y03.e(cursorN, "requires_battery_not_low");
                int iE27 = AbstractC9137y03.e(cursorN, "requires_storage_not_low");
                int iE28 = AbstractC9137y03.e(cursorN, "trigger_content_update_delay");
                int iE29 = AbstractC9137y03.e(cursorN, "trigger_max_content_delay");
                int iE30 = AbstractC9137y03.e(cursorN, "content_uri_triggers");
                int i = iE14;
                ArrayList arrayList = new ArrayList(cursorN.getCount());
                while (cursorN.moveToNext()) {
                    String string = cursorN.isNull(iE) ? null : cursorN.getString(iE);
                    int iJ = Ng3.j(cursorN.getInt(iE2));
                    String string2 = cursorN.isNull(iE3) ? null : cursorN.getString(iE3);
                    String string3 = cursorN.isNull(iE4) ? null : cursorN.getString(iE4);
                    C4182fW c4182fWA = C4182fW.a(cursorN.isNull(iE5) ? null : cursorN.getBlob(iE5));
                    C4182fW c4182fWA2 = C4182fW.a(cursorN.isNull(iE6) ? null : cursorN.getBlob(iE6));
                    long j = cursorN.getLong(iE7);
                    long j2 = cursorN.getLong(iE8);
                    long j3 = cursorN.getLong(iE9);
                    int i2 = cursorN.getInt(iE10);
                    int iG = Ng3.g(cursorN.getInt(iE11));
                    long j4 = cursorN.getLong(iE12);
                    long j5 = cursorN.getLong(iE13);
                    int i3 = i;
                    long j6 = cursorN.getLong(i3);
                    int i4 = iE;
                    int i5 = iE15;
                    long j7 = cursorN.getLong(i5);
                    iE15 = i5;
                    iE16 = iE16;
                    boolean z = cursorN.getInt(iE16) != 0;
                    int i6 = Ng3.i(cursorN.getInt(iE17));
                    iE17 = iE17;
                    int i7 = iE18;
                    int i8 = cursorN.getInt(i7);
                    iE18 = i7;
                    int i9 = iE19;
                    int i10 = cursorN.getInt(i9);
                    iE19 = i9;
                    int i11 = iE20;
                    long j8 = cursorN.getLong(i11);
                    iE20 = i11;
                    int i12 = iE21;
                    int i13 = cursorN.getInt(i12);
                    iE21 = i12;
                    int i14 = iE22;
                    int i15 = cursorN.getInt(i14);
                    iE22 = i14;
                    int i16 = iE23;
                    int iH = Ng3.h(cursorN.getInt(i16));
                    iE23 = i16;
                    iE24 = iE24;
                    boolean z2 = cursorN.getInt(iE24) != 0;
                    boolean z3 = cursorN.getInt(iE25) != 0;
                    boolean z4 = cursorN.getInt(iE26) != 0;
                    boolean z5 = cursorN.getInt(iE27) != 0;
                    long j9 = cursorN.getLong(iE28);
                    iE28 = iE28;
                    int i17 = iE29;
                    long j10 = cursorN.getLong(i17);
                    iE29 = i17;
                    int i18 = iE30;
                    iE30 = i18;
                    arrayList.add(new C9006xW2(string, iJ, string2, string3, c4182fWA, c4182fWA2, j, j2, j3, new C5504kS(iH, z2, z3, z4, z5, j9, j10, Ng3.c(cursorN.isNull(i18) ? null : cursorN.getBlob(i18))), i2, iG, j4, j5, j6, j7, z, i6, i8, i10, j8, i13, i15));
                    iE = i4;
                    i = i3;
                }
                cursorN.close();
                dw1.m();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorN.close();
                dw1.m();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            dw1 = dw1G;
        }
    }

    public ArrayList k() {
        DW1 dw1;
        DW1 dw1G = DW1.g(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(dw1G, null);
        try {
            int iE = AbstractC9137y03.e(cursorN, "id");
            int iE2 = AbstractC9137y03.e(cursorN, "state");
            int iE3 = AbstractC9137y03.e(cursorN, "worker_class_name");
            int iE4 = AbstractC9137y03.e(cursorN, "input_merger_class_name");
            int iE5 = AbstractC9137y03.e(cursorN, "input");
            int iE6 = AbstractC9137y03.e(cursorN, "output");
            int iE7 = AbstractC9137y03.e(cursorN, "initial_delay");
            int iE8 = AbstractC9137y03.e(cursorN, "interval_duration");
            int iE9 = AbstractC9137y03.e(cursorN, "flex_duration");
            int iE10 = AbstractC9137y03.e(cursorN, "run_attempt_count");
            int iE11 = AbstractC9137y03.e(cursorN, "backoff_policy");
            int iE12 = AbstractC9137y03.e(cursorN, "backoff_delay_duration");
            int iE13 = AbstractC9137y03.e(cursorN, "last_enqueue_time");
            int iE14 = AbstractC9137y03.e(cursorN, "minimum_retention_duration");
            dw1 = dw1G;
            try {
                int iE15 = AbstractC9137y03.e(cursorN, "schedule_requested_at");
                int iE16 = AbstractC9137y03.e(cursorN, "run_in_foreground");
                int iE17 = AbstractC9137y03.e(cursorN, "out_of_quota_policy");
                int iE18 = AbstractC9137y03.e(cursorN, "period_count");
                int iE19 = AbstractC9137y03.e(cursorN, "generation");
                int iE20 = AbstractC9137y03.e(cursorN, "next_schedule_time_override");
                int iE21 = AbstractC9137y03.e(cursorN, "next_schedule_time_override_generation");
                int iE22 = AbstractC9137y03.e(cursorN, "stop_reason");
                int iE23 = AbstractC9137y03.e(cursorN, "required_network_type");
                int iE24 = AbstractC9137y03.e(cursorN, "requires_charging");
                int iE25 = AbstractC9137y03.e(cursorN, "requires_device_idle");
                int iE26 = AbstractC9137y03.e(cursorN, "requires_battery_not_low");
                int iE27 = AbstractC9137y03.e(cursorN, "requires_storage_not_low");
                int iE28 = AbstractC9137y03.e(cursorN, "trigger_content_update_delay");
                int iE29 = AbstractC9137y03.e(cursorN, "trigger_max_content_delay");
                int iE30 = AbstractC9137y03.e(cursorN, "content_uri_triggers");
                int i = iE14;
                ArrayList arrayList = new ArrayList(cursorN.getCount());
                while (cursorN.moveToNext()) {
                    String string = cursorN.isNull(iE) ? null : cursorN.getString(iE);
                    int iJ = Ng3.j(cursorN.getInt(iE2));
                    String string2 = cursorN.isNull(iE3) ? null : cursorN.getString(iE3);
                    String string3 = cursorN.isNull(iE4) ? null : cursorN.getString(iE4);
                    C4182fW c4182fWA = C4182fW.a(cursorN.isNull(iE5) ? null : cursorN.getBlob(iE5));
                    C4182fW c4182fWA2 = C4182fW.a(cursorN.isNull(iE6) ? null : cursorN.getBlob(iE6));
                    long j = cursorN.getLong(iE7);
                    long j2 = cursorN.getLong(iE8);
                    long j3 = cursorN.getLong(iE9);
                    int i2 = cursorN.getInt(iE10);
                    int iG = Ng3.g(cursorN.getInt(iE11));
                    long j4 = cursorN.getLong(iE12);
                    long j5 = cursorN.getLong(iE13);
                    int i3 = i;
                    long j6 = cursorN.getLong(i3);
                    int i4 = iE;
                    int i5 = iE15;
                    long j7 = cursorN.getLong(i5);
                    iE15 = i5;
                    iE16 = iE16;
                    boolean z = cursorN.getInt(iE16) != 0;
                    int i6 = Ng3.i(cursorN.getInt(iE17));
                    iE17 = iE17;
                    int i7 = iE18;
                    int i8 = cursorN.getInt(i7);
                    iE18 = i7;
                    int i9 = iE19;
                    int i10 = cursorN.getInt(i9);
                    iE19 = i9;
                    int i11 = iE20;
                    long j8 = cursorN.getLong(i11);
                    iE20 = i11;
                    int i12 = iE21;
                    int i13 = cursorN.getInt(i12);
                    iE21 = i12;
                    int i14 = iE22;
                    int i15 = cursorN.getInt(i14);
                    iE22 = i14;
                    int i16 = iE23;
                    int iH = Ng3.h(cursorN.getInt(i16));
                    iE23 = i16;
                    iE24 = iE24;
                    boolean z2 = cursorN.getInt(iE24) != 0;
                    boolean z3 = cursorN.getInt(iE25) != 0;
                    boolean z4 = cursorN.getInt(iE26) != 0;
                    boolean z5 = cursorN.getInt(iE27) != 0;
                    long j9 = cursorN.getLong(iE28);
                    iE28 = iE28;
                    int i17 = iE29;
                    long j10 = cursorN.getLong(i17);
                    iE29 = i17;
                    int i18 = iE30;
                    iE30 = i18;
                    arrayList.add(new C9006xW2(string, iJ, string2, string3, c4182fWA, c4182fWA2, j, j2, j3, new C5504kS(iH, z2, z3, z4, z5, j9, j10, Ng3.c(cursorN.isNull(i18) ? null : cursorN.getBlob(i18))), i2, iG, j4, j5, j6, j7, z, i6, i8, i10, j8, i13, i15));
                    iE = i4;
                    i = i3;
                }
                cursorN.close();
                dw1.m();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorN.close();
                dw1.m();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            dw1 = dw1G;
        }
    }

    public int l(String str) {
        DW1 dw1G = DW1.g(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            dw1G.A(1);
        } else {
            dw1G.q(1, str);
        }
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        Integer numValueOf = null;
        Cursor cursorN = workDatabase.n(dw1G, null);
        try {
            int iJ = 0;
            if (cursorN.moveToFirst()) {
                if (!cursorN.isNull(0)) {
                    numValueOf = Integer.valueOf(cursorN.getInt(0));
                }
                if (numValueOf != null) {
                    iJ = Ng3.j(numValueOf.intValue());
                }
            }
            return iJ;
        } finally {
            cursorN.close();
            dw1G.m();
        }
    }

    public Object m() {
        return ((RY) this.h).getValue();
    }

    public ArrayList n(String str) {
        DW1 dw1G = DW1.g(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            dw1G.A(1);
        } else {
            dw1G.q(1, str);
        }
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(dw1G, null);
        try {
            ArrayList arrayList = new ArrayList(cursorN.getCount());
            while (cursorN.moveToNext()) {
                arrayList.add(cursorN.isNull(0) ? null : cursorN.getString(0));
            }
            return arrayList;
        } finally {
            cursorN.close();
            dw1G.m();
        }
    }

    public C9006xW2 o(String str) {
        DW1 dw1;
        C9006xW2 c9006xW2;
        DW1 dw1G = DW1.g(1, "SELECT * FROM workspec WHERE id=?");
        if (str == null) {
            dw1G.A(1);
        } else {
            dw1G.q(1, str);
        }
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(dw1G, null);
        try {
            int iE = AbstractC9137y03.e(cursorN, "id");
            int iE2 = AbstractC9137y03.e(cursorN, "state");
            int iE3 = AbstractC9137y03.e(cursorN, "worker_class_name");
            int iE4 = AbstractC9137y03.e(cursorN, "input_merger_class_name");
            int iE5 = AbstractC9137y03.e(cursorN, "input");
            int iE6 = AbstractC9137y03.e(cursorN, "output");
            int iE7 = AbstractC9137y03.e(cursorN, "initial_delay");
            int iE8 = AbstractC9137y03.e(cursorN, "interval_duration");
            int iE9 = AbstractC9137y03.e(cursorN, "flex_duration");
            int iE10 = AbstractC9137y03.e(cursorN, "run_attempt_count");
            int iE11 = AbstractC9137y03.e(cursorN, "backoff_policy");
            int iE12 = AbstractC9137y03.e(cursorN, "backoff_delay_duration");
            int iE13 = AbstractC9137y03.e(cursorN, "last_enqueue_time");
            int iE14 = AbstractC9137y03.e(cursorN, "minimum_retention_duration");
            dw1 = dw1G;
            try {
                int iE15 = AbstractC9137y03.e(cursorN, "schedule_requested_at");
                int iE16 = AbstractC9137y03.e(cursorN, "run_in_foreground");
                int iE17 = AbstractC9137y03.e(cursorN, "out_of_quota_policy");
                int iE18 = AbstractC9137y03.e(cursorN, "period_count");
                int iE19 = AbstractC9137y03.e(cursorN, "generation");
                int iE20 = AbstractC9137y03.e(cursorN, "next_schedule_time_override");
                int iE21 = AbstractC9137y03.e(cursorN, "next_schedule_time_override_generation");
                int iE22 = AbstractC9137y03.e(cursorN, "stop_reason");
                int iE23 = AbstractC9137y03.e(cursorN, "required_network_type");
                int iE24 = AbstractC9137y03.e(cursorN, "requires_charging");
                int iE25 = AbstractC9137y03.e(cursorN, "requires_device_idle");
                int iE26 = AbstractC9137y03.e(cursorN, "requires_battery_not_low");
                int iE27 = AbstractC9137y03.e(cursorN, "requires_storage_not_low");
                int iE28 = AbstractC9137y03.e(cursorN, "trigger_content_update_delay");
                int iE29 = AbstractC9137y03.e(cursorN, "trigger_max_content_delay");
                int iE30 = AbstractC9137y03.e(cursorN, "content_uri_triggers");
                if (cursorN.moveToFirst()) {
                    c9006xW2 = new C9006xW2(cursorN.isNull(iE) ? null : cursorN.getString(iE), Ng3.j(cursorN.getInt(iE2)), cursorN.isNull(iE3) ? null : cursorN.getString(iE3), cursorN.isNull(iE4) ? null : cursorN.getString(iE4), C4182fW.a(cursorN.isNull(iE5) ? null : cursorN.getBlob(iE5)), C4182fW.a(cursorN.isNull(iE6) ? null : cursorN.getBlob(iE6)), cursorN.getLong(iE7), cursorN.getLong(iE8), cursorN.getLong(iE9), new C5504kS(Ng3.h(cursorN.getInt(iE23)), cursorN.getInt(iE24) != 0, cursorN.getInt(iE25) != 0, cursorN.getInt(iE26) != 0, cursorN.getInt(iE27) != 0, cursorN.getLong(iE28), cursorN.getLong(iE29), Ng3.c(cursorN.isNull(iE30) ? null : cursorN.getBlob(iE30))), cursorN.getInt(iE10), Ng3.g(cursorN.getInt(iE11)), cursorN.getLong(iE12), cursorN.getLong(iE13), cursorN.getLong(iE14), cursorN.getLong(iE15), cursorN.getInt(iE16) != 0, Ng3.i(cursorN.getInt(iE17)), cursorN.getInt(iE18), cursorN.getInt(iE19), cursorN.getLong(iE20), cursorN.getInt(iE21), cursorN.getInt(iE22));
                } else {
                    c9006xW2 = null;
                }
                cursorN.close();
                dw1.m();
                return c9006xW2;
            } catch (Throwable th) {
                th = th;
                cursorN.close();
                dw1.m();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            dw1 = dw1G;
        }
    }

    public ArrayList p(String str) {
        DW1 dw1G = DW1.g(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            dw1G.A(1);
        } else {
            dw1G.q(1, str);
        }
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(dw1G, null);
        try {
            ArrayList arrayList = new ArrayList(cursorN.getCount());
            while (cursorN.moveToNext()) {
                String string = cursorN.isNull(0) ? null : cursorN.getString(0);
                int iJ = Ng3.j(cursorN.getInt(1));
                C8738wW2 c8738wW2 = new C8738wW2();
                c8738wW2.a = string;
                c8738wW2.b = iJ;
                arrayList.add(c8738wW2);
            }
            return arrayList;
        } finally {
            cursorN.close();
            dw1G.m();
        }
    }

    public void q(long j, String str) {
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        C6688or2 c6688or2 = (C6688or2) this.l;
        C9323yh0 c9323yh0A = c6688or2.a();
        c9323yh0A.b0(1, j);
        if (str == null) {
            c9323yh0A.A(2);
        } else {
            c9323yh0A.q(2, str);
        }
        workDatabase.c();
        try {
            c9323yh0A.d();
            workDatabase.p();
        } finally {
            workDatabase.k();
            c6688or2.e(c9323yh0A);
        }
    }

    public float r(float f) {
        float fI = (Float.isNaN(i()) ? 0.0f : i()) + f;
        float fC = f().c();
        Float fU = AbstractC6552oM.U(f().a.values());
        return AbstractC9316yf3.h(fI, fC, fU != null ? fU.floatValue() : Float.NaN);
    }

    public float s() {
        if (!Float.isNaN(i())) {
            return i();
        }
        throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?".toString());
    }

    public void t(int i, String str) {
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        C6688or2 c6688or2 = (C6688or2) this.k;
        C9323yh0 c9323yh0A = c6688or2.a();
        if (str == null) {
            c9323yh0A.A(1);
        } else {
            c9323yh0A.q(1, str);
        }
        c9323yh0A.b0(2, i);
        workDatabase.c();
        try {
            c9323yh0A.d();
            workDatabase.p();
        } finally {
            workDatabase.k();
            c6688or2.e(c9323yh0A);
        }
    }

    public void u(Object obj) {
        ((C9126xy1) this.g).setValue(obj);
    }

    public void v(Object obj) {
        ((C9126xy1) this.l).setValue(obj);
    }

    public void w(long j, String str) {
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        C6688or2 c6688or2 = (C6688or2) this.h;
        C9323yh0 c9323yh0A = c6688or2.a();
        c9323yh0A.b0(1, j);
        if (str == null) {
            c9323yh0A.A(2);
        } else {
            c9323yh0A.q(2, str);
        }
        workDatabase.c();
        try {
            c9323yh0A.d();
            workDatabase.p();
        } finally {
            workDatabase.k();
            c6688or2.e(c9323yh0A);
        }
    }

    public void x(String str, C4182fW c4182fW) throws Throwable {
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        C6688or2 c6688or2 = (C6688or2) this.g;
        C9323yh0 c9323yh0A = c6688or2.a();
        byte[] bArrB = C4182fW.b(c4182fW);
        if (bArrB == null) {
            c9323yh0A.A(1);
        } else {
            c9323yh0A.h0(1, bArrB);
        }
        if (str == null) {
            c9323yh0A.A(2);
        } else {
            c9323yh0A.q(2, str);
        }
        workDatabase.c();
        try {
            c9323yh0A.d();
            workDatabase.p();
        } finally {
            workDatabase.k();
            c6688or2.e(c9323yh0A);
        }
    }

    public void y(int i, String str) {
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        C6688or2 c6688or2 = (C6688or2) this.d;
        C9323yh0 c9323yh0A = c6688or2.a();
        c9323yh0A.b0(1, Ng3.q(i));
        if (str == null) {
            c9323yh0A.A(2);
        } else {
            c9323yh0A.q(2, str);
        }
        workDatabase.c();
        try {
            c9323yh0A.d();
            workDatabase.p();
        } finally {
            workDatabase.k();
            c6688or2.e(c9323yh0A);
        }
    }

    public void z(int i, String str) {
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.b();
        C6688or2 c6688or2 = (C6688or2) this.n;
        C9323yh0 c9323yh0A = c6688or2.a();
        c9323yh0A.b0(1, i);
        if (str == null) {
            c9323yh0A.A(2);
        } else {
            c9323yh0A.q(2, str);
        }
        workDatabase.c();
        try {
            c9323yh0A.d();
            workDatabase.p();
        } finally {
            workDatabase.k();
            c6688or2.e(c9323yh0A);
        }
    }

    public C9274yW2(Object obj, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC9302yd interfaceC9302yd, InterfaceC0139Bi0 interfaceC0139Bi1) {
        this.a = interfaceC0139Bi0;
        this.b = interfaceC0035Ai0;
        this.c = interfaceC9302yd;
        this.d = interfaceC0139Bi1;
        this.e = new C8388vC0();
        this.f = new AW2(this);
        H53 h53 = H53.Y;
        this.g = T03.h(obj, h53);
        this.h = T03.d(new C9446z9(this, 4));
        this.i = T03.d(new C9446z9(this, 2));
        this.j = Xe3.c(Float.NaN);
        T03.e(new C9446z9(this, 3), h53);
        this.k = Xe3.c(0.0f);
        this.l = T03.h(null, h53);
        this.m = T03.h(new IU0(R50.O), h53);
        this.n = new D9(this);
    }
}
