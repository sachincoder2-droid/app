package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: xX1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C9009xX1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9009xX1(Object obj, int i) {
        super(2);
        this.P = i;
        this.Q = obj;
    }

    /* JADX WARN: Code duplicated, block: B:227:0x0528 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:228:0x052a A[LOOP:2: B:214:0x04eb->B:228:0x052a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:293:0x0760 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:295:0x0763  */
    /* JADX WARN: Code duplicated, block: B:298:0x0769  */
    /* JADX WARN: Code duplicated, block: B:313:0x055f A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:298:0x0769, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        Collection collectionC0;
        int i;
        char c;
        SD0 sd0 = null;
        switch (this.P) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                NU nu = (NU) obj2;
                OU key = nu.getKey();
                NU nuN = ((C8205uX1) this.Q).S.N(key);
                if (key != Rg3.X) {
                    return Integer.valueOf(nu != nuN ? Integer.MIN_VALUE : iIntValue + 1);
                }
                SD0 sd1 = (SD0) nuN;
                for (SD0 parent = (SD0) nu; parent != null; parent = parent.getParent()) {
                    if (parent == sd1 || !(parent instanceof KZ1)) {
                        sd0 = parent;
                        if (sd0 == sd1) {
                            if (sd1 != null) {
                                iIntValue++;
                            }
                            return Integer.valueOf(iIntValue);
                        }
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + sd0 + ", expected child of " + sd1 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                }
                if (sd0 == sd1) {
                    if (sd1 != null) {
                        iIntValue++;
                    }
                    return Integer.valueOf(iIntValue);
                }
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + sd0 + ", expected child of " + sd1 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
            case 1:
                float fFloatValue = ((Number) obj).floatValue();
                float fFloatValue2 = ((Number) obj2).floatValue();
                C6194n12 c6194n12 = (C6194n12) this.Q;
                AbstractC5030if3.f(c6194n12.E0(), null, 0, new C5658l12(c6194n12, fFloatValue, fFloatValue2, null), 3);
                return Boolean.TRUE;
            case 2:
                InterfaceC7876tI0 interfaceC7876tI0C = ((C9066xj1) obj).c();
                InterfaceC7876tI0 interfaceC7876tI0C2 = ((C9066xj1) obj2).c();
                InterfaceC7876tI0 interfaceC7876tI0 = (InterfaceC7876tI0) this.Q;
                long jT = interfaceC7876tI0C != null ? interfaceC7876tI0.t(interfaceC7876tI0C, 0L) : 0L;
                long jT2 = interfaceC7876tI0C2 != null ? interfaceC7876tI0.t(interfaceC7876tI0C2, 0L) : 0L;
                return Integer.valueOf(C1935Sp1.f(jT) == C1935Sp1.f(jT2) ? B52.c(Float.valueOf(C1935Sp1.e(jT)), Float.valueOf(C1935Sp1.e(jT2))) : B52.c(Float.valueOf(C1935Sp1.f(jT)), Float.valueOf(C1935Sp1.f(jT2))));
            case 3:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    LQ1 lq1 = C5544kb2.a;
                    C1980Ta2 c1980Ta2 = (C1980Ta2) this.Q;
                    DA2.b(NK.h(AbstractC2868ab2.b("Delete all ", C5544kb2.c(c1980Ta2.b), " in \""), c1980Ta2.a, "\"? They are removed from the server now and cannot be brought back. The page itself is not changed."), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
                }
                return UG2.a;
            case 4:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C8759wb2 c8759wb2 = (C8759wb2) ((InterfaceC9027xb2) this.Q);
                    String strJ = AbstractC5952m63.j(R.string.toolsui_sites_publishing, new Object[]{c8759wb2.a}, c7639sQ2);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strJ, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ2, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ2, d.f(C2527Yh1.b, 4));
                    String strJ2 = AbstractC5952m63.j(R.string.toolsui_sites_publishing_body, new Object[]{c8759wb2.b, "getmaya.cloud"}, c7639sQ2);
                    c4506gi.a();
                    DA2.b(strJ2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65530);
                }
                return UG2.a;
            case 5:
                float fFloatValue3 = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                List list = AbstractC3156bf2.a;
                ((C8054ty1) this.Q).i(fFloatValue3);
                return UG2.a;
            case 6:
                Set set = (Set) obj;
                if (set instanceof FY1) {
                    C5319jk1 c5319jk1 = ((FY1) set).O;
                    Object[] objArr = c5319jk1.b;
                    long[] jArr = c5319jk1.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i2 = 0;
                        while (true) {
                            long j = jArr[i2];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i3 = 8 - ((~(i2 - length)) >>> 31);
                                int i4 = 0;
                                while (true) {
                                    if (i4 < i3) {
                                        if ((255 & j) < 128) {
                                            Object obj3 = objArr[(i2 << 3) + i4];
                                            if (!(obj3 instanceof AbstractC4526gm2) || ((AbstractC4526gm2) obj3).c(4)) {
                                                ((InterfaceC8659wD) this.Q).s(set);
                                            }
                                        }
                                        j >>= 8;
                                        i4++;
                                    } else if (i3 == 8) {
                                        if (i2 != length) {
                                            i2++;
                                        }
                                    }
                                }
                            } else if (i2 != length) {
                                i2++;
                            }
                        }
                    }
                } else {
                    Set set2 = set;
                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                        for (Object obj4 : set2) {
                            if (!(obj4 instanceof AbstractC4526gm2) || ((AbstractC4526gm2) obj4).c(4)) {
                                ((InterfaceC8659wD) this.Q).s(set);
                            }
                        }
                    }
                }
                return UG2.a;
            case 7:
                Collection collection = (Set) obj;
                while (true) {
                    C3701dh2 c3701dh2 = (C3701dh2) this.Q;
                    AtomicReference atomicReference = c3701dh2.b;
                    Object obj5 = atomicReference.get();
                    if (obj5 == null) {
                        collectionC0 = collection;
                    } else if (obj5 instanceof Set) {
                        collectionC0 = AbstractC6820pM.i(obj5, collection);
                    } else {
                        if (!(obj5 instanceof List)) {
                            AbstractC5255jW2.d("Unexpected notification");
                            throw null;
                        }
                        collectionC0 = AbstractC6552oM.c0(Collections.singletonList(collection), (Collection) obj5);
                    }
                    do {
                        if (atomicReference.compareAndSet(obj5, collectionC0)) {
                            if (C3701dh2.a(c3701dh2)) {
                                c3701dh2.a.k(new C4956iO1(c3701dh2, 16));
                            }
                            return UG2.a;
                        }
                    } while (atomicReference.get() == obj5);
                }
                break;
            case 8:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    DA2.b(((EnumC2778aF1) this.Q).P, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131070);
                }
                return UG2.a;
            case 9:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    String strI = AbstractC5952m63.i(((C5013ic0) this.Q) == null ? R.string.settings_safety_sos_new_contact : R.string.settings_safety_sos_edit_contact, c7639sQ4);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 0, 0, 131066);
                }
                return UG2.a;
            case 10:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    DA2.b(((C4714hV) this.Q).b, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ5, 0, 0, 131070);
                }
                return UG2.a;
            case 11:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    DA2.b(((C0369Dn2) this.Q).a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ6, 0, 0, 131070);
                }
                return UG2.a;
            case 12:
                C7639sQ c7639sQ7 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    c7639sQ7.b0(232324144);
                    String strI2 = ((C0265Cn2) this.Q).b;
                    if (AbstractC8011tn2.o(strI2)) {
                        strI2 = AbstractC5952m63.i(R.string.settings_voice_common_unnamed, c7639sQ7);
                    }
                    c7639sQ7.r(false);
                    DA2.b(AbstractC5952m63.j(R.string.settings_voice_subagents_delete_body, new Object[]{strI2}, c7639sQ7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ7, 0, 0, 131070);
                }
                return UG2.a;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ8 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    int iOrdinal = ((EnumC7858tD2) this.Q).ordinal();
                    if (iOrdinal == 0) {
                        i = R.string.settings_safety_touchguard_sens_low;
                    } else if (iOrdinal == 1) {
                        i = R.string.settings_safety_touchguard_sens_medium;
                    } else {
                        if (iOrdinal != 2) {
                            throw new C6288nN();
                        }
                        i = R.string.settings_safety_touchguard_sens_high;
                    }
                    DA2.b(AbstractC5952m63.i(i, c7639sQ8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ8, 0, 0, 131070);
                }
                return UG2.a;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ9 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    DA2.b(((EnumC2746a8) this.Q).O, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ9, 0, 0, 131070);
                }
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                int iIntValue2 = ((Number) obj).intValue();
                String str = (String) obj2;
                AO2 ao2 = (AO2) this.Q;
                if (ao2.M2 && !AbstractC8011tn2.o(str) && ao2.l0(250L)) {
                    try {
                        YM ym = ao2.r2;
                        if (ym != null && ao2.f4 == 3 && !ao2.O3 && ao2.M2 && ym.f == iIntValue2 && !ym.j) {
                            long jP0 = ao2.P0();
                            ao2.J3.unlock();
                            if (!ao2.g0(jP0, str)) {
                                C6405no c6405noA = AbstractC6673oo.a(str);
                                int iC = AbstractC0094Ax.C(c6405noA.a);
                                if (iC != 0 && ((iC == 1 || (iC != 4 && c6405noA.b >= 3)) && ao2.l0(250L))) {
                                    try {
                                        YM ym2 = ao2.r2;
                                        if (ym2 != null && ao2.f4 == 3 && !ao2.O3 && ao2.M2 && ym2.f == iIntValue2) {
                                            if (ym2.g && !ym2.j && ym2.a) {
                                                ym2.j = true;
                                                c = 2;
                                            } else {
                                                c = 1;
                                            }
                                            if (c != 2) {
                                                ao2.J3.unlock();
                                            } else {
                                                InterfaceC0035Ai0 interfaceC0035Ai0 = ao2.s2;
                                                ao2.s2 = null;
                                                long jNanoTime = (System.nanoTime() - ao2.N3) / 1000000;
                                                ao2.J3.unlock();
                                                C6405no c6405noA2 = AbstractC6673oo.a(str);
                                                synchronized (ao2.s1) {
                                                    ao2.s1.k++;
                                                }
                                                StringBuilder sbL = AbstractC1329Mu.l("BARGE listen cut by=interim class=", c6405noA2.b, AbstractC3708dj.b(c6405noA2.a), " words=", " left_ms=");
                                                sbL.append(jP0);
                                                sbL.append(" listen_ms=");
                                                sbL.append(jNanoTime);
                                                AO2.N0(sbL.toString());
                                                ao2.J0(interfaceC0035Ai0);
                                            }
                                        } else {
                                            ao2.J3.unlock();
                                        }
                                    } catch (Throwable th) {
                                        ao2.J3.unlock();
                                        throw th;
                                    }
                                }
                            }
                        } else {
                            ao2.J3.unlock();
                        }
                    } catch (Throwable th2) {
                        ao2.J3.unlock();
                        throw th2;
                    }
                }
                return UG2.a;
            case 16:
                return new WB0(((X8) this.Q).a(0L, ((C3568dC0) obj).a, (EnumC8144uI0) obj2));
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ10 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    DA2.b(AbstractC6079mb1.e("\"", ((C3952ee1) this.Q).b, "\""), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ10, 0, 0, 131070);
                }
                return UG2.a;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ11 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    DA2.b(AbstractC5952m63.j(R.string.shell_yaad_field_edit_title, new Object[]{AbstractC7534s13.h(((CL1) this.Q).a, c7639sQ11)}, c7639sQ11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ11, 0, 0, 131070);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ12 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    DA2.b(AbstractC6079mb1.e("\"", ((JJ2) this.Q).b, "\""), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ12, 0, 0, 131070);
                }
                return UG2.a;
        }
    }
}
