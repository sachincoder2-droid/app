package defpackage;

import android.graphics.Rect;
import android.media.MediaCodecInfo;
import android.view.FocusFinder;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: da, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3663da extends AbstractC1386Ni0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3663da(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.W = i3;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        Boolean bool;
        Object nu1;
        Object obj2;
        NJ2 nj2;
        String str;
        XM xm;
        int iB;
        boolean z;
        Integer numValueOf;
        int i = 1;
        enumC1337Mw = null;
        EnumC1337Mw enumC1337Mw = null;
        boolean zE = false;
        z = 0;
        z = 0;
        boolean z2 = 0;
        zE = false;
        zE = false;
        switch (this.W) {
            case 0:
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) obj;
                C8266uk1 c8266uk1 = ((C6608oa) this.P).e1;
                if (!c8266uk1.i(interfaceC0035Ai0)) {
                    c8266uk1.c(interfaceC0035Ai0);
                }
                return UG2.a;
            case 1:
                int i2 = ((C6366nf0) obj).a;
                C6608oa c6608oa = (C6608oa) this.P;
                c6608oa.getClass();
                if (!C6366nf0.a(i2, 7) && !C6366nf0.a(i2, 8)) {
                    Integer numH = I83.h(i2);
                    if (numH == null) {
                        throw new IllegalStateException("Invalid focus direction".toString());
                    }
                    int iIntValue = numH.intValue();
                    C6298nP1 c6298nP1T = c6608oa.t();
                    Rect rectG = c6298nP1T != null ? Lf3.g(c6298nP1T) : null;
                    FocusFinder focusFinder = FocusFinder.getInstance();
                    View viewFindNextFocus = rectG == null ? focusFinder.findNextFocus(c6608oa, c6608oa.findFocus(), iIntValue) : focusFinder.findNextFocusFromRect(c6608oa, rectG, iIntValue);
                    if (viewFindNextFocus != null) {
                        zE = I83.e(viewFindNextFocus, Integer.valueOf(iIntValue), rectG);
                    }
                }
                return Boolean.valueOf(zE);
            case 2:
                LY1 ly1 = (LY1) obj;
                ((HY1) this.P).getClass();
                HashMap map = HY1.d;
                synchronized (map) {
                    try {
                        String str2 = ly1.b + "x" + ly1.c + "@" + ly1.d;
                        Object obj3 = map.get(str2);
                        Object obj4 = obj3;
                        if (obj3 == null) {
                            HY1 hy1 = HY1.a;
                            List list = (List) HY1.b.getValue();
                            boolean z3 = true;
                            if (!(!list.isEmpty()) || (HY1.c && ly1.a() > 1600)) {
                                z3 = false;
                                Boolean boolValueOf = Boolean.valueOf(z3);
                                map.put(str2, boolValueOf);
                                obj4 = boolValueOf;
                            } else {
                                if (!list.isEmpty()) {
                                    Iterator it = list.iterator();
                                    do {
                                        if (it.hasNext()) {
                                            try {
                                                nu1 = Boolean.valueOf(((MediaCodecInfo) it.next()).getCapabilitiesForType("video/avc").getVideoCapabilities().areSizeAndRateSupported(ly1.b, ly1.c, ly1.d));
                                            } catch (Throwable th) {
                                                nu1 = new NU1(th);
                                            }
                                            Boolean bool2 = Boolean.FALSE;
                                            boolean z4 = nu1 instanceof NU1;
                                            obj2 = nu1;
                                            if (z4) {
                                                obj2 = bool2;
                                            }
                                            break;
                                        }
                                    } while (!((Boolean) obj2).booleanValue());
                                    Boolean boolValueOf2 = Boolean.valueOf(z3);
                                    map.put(str2, boolValueOf2);
                                    obj4 = boolValueOf2;
                                }
                                z3 = false;
                                Boolean boolValueOf3 = Boolean.valueOf(z3);
                                map.put(str2, boolValueOf3);
                                obj4 = boolValueOf3;
                            }
                        }
                        bool = (Boolean) obj4;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return bool;
            case 3:
                String str3 = (String) obj;
                ((C5516kV) this.P).getClass();
                try {
                    return AbstractC3946ed0.m(new File(str3));
                } catch (Throwable unused) {
                    return null;
                }
            case 4:
                int i3 = ((C6366nf0) obj).a;
                ViewTreeObserverOnGlobalFocusChangeListenerC6902pf0 viewTreeObserverOnGlobalFocusChangeListenerC6902pf0 = (ViewTreeObserverOnGlobalFocusChangeListenerC6902pf0) this.P;
                viewTreeObserverOnGlobalFocusChangeListenerC6902pf0.getClass();
                View viewC = B83.c(viewTreeObserverOnGlobalFocusChangeListenerC6902pf0);
                if (viewC.isFocused() || viewC.hasFocus()) {
                    return C0335Df0.b;
                }
                return I83.e(viewC, I83.h(i3), B83.b(((C6608oa) S03.i(viewTreeObserverOnGlobalFocusChangeListenerC6902pf0)).getFocusOwner(), (View) S03.i(viewTreeObserverOnGlobalFocusChangeListenerC6902pf0), viewC)) ? C0335Df0.b : C0335Df0.c;
            case 5:
                int i4 = ((C6366nf0) obj).a;
                ViewTreeObserverOnGlobalFocusChangeListenerC6902pf0 viewTreeObserverOnGlobalFocusChangeListenerC6902pf1 = (ViewTreeObserverOnGlobalFocusChangeListenerC6902pf0) this.P;
                viewTreeObserverOnGlobalFocusChangeListenerC6902pf1.getClass();
                View viewC2 = B83.c(viewTreeObserverOnGlobalFocusChangeListenerC6902pf1);
                if (!viewC2.hasFocus()) {
                    return C0335Df0.b;
                }
                InterfaceC9045xf0 focusOwner = ((C6608oa) S03.i(viewTreeObserverOnGlobalFocusChangeListenerC6902pf1)).getFocusOwner();
                View view = (View) S03.i(viewTreeObserverOnGlobalFocusChangeListenerC6902pf1);
                if (!(viewC2 instanceof ViewGroup)) {
                    if (view.requestFocus()) {
                        return C0335Df0.b;
                    }
                    throw new IllegalStateException("host view did not take focus".toString());
                }
                Rect rectB = B83.b(focusOwner, view, viewC2);
                Integer numH2 = I83.h(i4);
                int iIntValue2 = numH2 != null ? numH2.intValue() : 130;
                FocusFinder focusFinder2 = FocusFinder.getInstance();
                View view2 = viewTreeObserverOnGlobalFocusChangeListenerC6902pf1.b0;
                View viewFindNextFocus2 = view2 != null ? focusFinder2.findNextFocus((ViewGroup) view, view2, iIntValue2) : focusFinder2.findNextFocusFromRect((ViewGroup) view, rectB, iIntValue2);
                if (viewFindNextFocus2 != null && B83.a(viewC2, viewFindNextFocus2)) {
                    viewFindNextFocus2.requestFocus(iIntValue2, rectB);
                    return C0335Df0.c;
                }
                if (view.requestFocus()) {
                    return C0335Df0.b;
                }
                throw new IllegalStateException("host view did not take focus".toString());
            case 6:
                C2561Yq c2561Yq = (C2561Yq) this.P;
                Integer num = (Integer) c2561Yq.c.get((String) obj);
                return Integer.valueOf(num != null ? c2561Yq.f.a[num.intValue()] : 0);
            case 7:
                C2561Yq c2561Yq2 = (C2561Yq) this.P;
                Integer num2 = (Integer) c2561Yq2.c.get((String) obj);
                return Integer.valueOf(num2 != null ? c2561Yq2.f.a[num2.intValue()] : 0);
            case 8:
                ((InterfaceC7584sC0) this.P).b((Throwable) obj);
                return UG2.a;
            case 9:
                C1441Nw c1441Nw = (C1441Nw) obj;
                ((C1545Ow) this.P).getClass();
                if (c1441Nw.a && !c1441Nw.c) {
                    enumC1337Mw = EnumC1337Mw.Q;
                }
                return new C5911ly1(C1441Nw.a(c1441Nw, false, false, true, 3), enumC1337Mw);
            case 10:
                ((C1545Ow) this.P).getClass();
                return C1545Ow.a((C1441Nw) obj);
            case 11:
                ((C1545Ow) this.P).getClass();
                return C1545Ow.a((C1441Nw) obj);
            case 12:
                C6119mj1.a((C6119mj1) this.P, (NJ2) obj);
                return UG2.a;
            case TYPE_UINT32_VALUE:
                C6119mj1.a((C6119mj1) this.P, (NJ2) obj);
                return UG2.a;
            case TYPE_ENUM_VALUE:
                NJ2 nj3 = (NJ2) obj;
                ((C4521gl1) this.P).getClass();
                C6931pl1 c6931pl1 = C8806wl1.b;
                long jC = C4521gl1.c(nj3.a);
                long jC2 = C4521gl1.c(nj3.b);
                synchronized (c6931pl1) {
                    try {
                        long j = c6931pl1.l;
                        if (j > 0) {
                            jC = j;
                        }
                        boolean zC = j > 0 ? c6931pl1.n : c6931pl1.c(jC);
                        boolean z5 = c6931pl1.m;
                        if (c6931pl1.b) {
                            nj2 = nj3;
                            if (c6931pl1.c > jC2) {
                                i = 2;
                            } else if (z5) {
                                i = 3;
                            } else {
                                i = (c6931pl1.e || jC < c6931pl1.i()) ? 4 : 5;
                            }
                        } else {
                            nj2 = nj3;
                        }
                        if (i == 3) {
                            c6931pl1.d(jC2, jC2 - jC <= 1800);
                        } else if (i == 4 && !zC) {
                            c6931pl1.e(jC2);
                        }
                        c6931pl1.o = jC;
                        c6931pl1.p = jC2;
                        c6931pl1.l = 0L;
                        c6931pl1.m = false;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                float f = C4521gl1.s;
                C4521gl1.s = 0.0f;
                NJ2 nj4 = nj2;
                if (nj4.d) {
                    long jC3 = C4521gl1.c(nj4.b);
                    synchronized (c6931pl1) {
                        c6931pl1.l = jC3;
                        c6931pl1.m = false;
                        c6931pl1.n = c6931pl1.c(jC3);
                    }
                }
                int iC = AbstractC0094Ax.C(i);
                if (iC != 0 && iC != 1) {
                    if (iC == 2) {
                        str = "pass why=spot";
                    } else if (iC == 3) {
                        str = "pass why=window";
                    } else {
                        if (iC != 4) {
                            throw new C6288nN();
                        }
                        str = "hold why=no_name";
                    }
                    File file = AbstractC3806e6.a;
                    String str4 = C4521gl1.l;
                    int i5 = (int) (nj4.b - nj4.a);
                    String strA = C4521gl1.a(f);
                    StringBuilder sbN = AbstractC0094Ax.n("NAME gate ", str, " engine=", str4, " state=name ms=");
                    sbN.append(i5);
                    sbN.append(" peak=");
                    sbN.append(strA);
                    AbstractC3806e6.c(sbN.toString());
                }
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                ((C3046bF1) ((InterfaceC2142Up0) this.P)).a(((C2246Vp0) obj).a);
                return UG2.a;
            case 16:
                ((C3046bF1) ((InterfaceC2142Up0) this.P)).a(((C2246Vp0) obj).a);
                return UG2.a;
            case TYPE_SINT32_VALUE:
                ((C3046bF1) ((InterfaceC2142Up0) this.P)).a(((C2246Vp0) obj).a);
                return UG2.a;
            default:
                KeyEvent keyEvent = ((C7596sF0) obj).a;
                C2392Wz2 c2392Wz2 = (C2392Wz2) this.P;
                c2392Wz2.getClass();
                if (keyEvent.getAction() != 0 || Character.isISOControl(keyEvent.getUnicodeChar())) {
                    xm = null;
                } else {
                    UW uw = c2392Wz2.i;
                    uw.getClass();
                    int unicodeChar = keyEvent.getUnicodeChar();
                    if ((Integer.MIN_VALUE & unicodeChar) != 0) {
                        uw.a = Integer.valueOf(unicodeChar & Reader.READ_DONE);
                        numValueOf = null;
                    } else {
                        Integer num3 = uw.a;
                        if (num3 != null) {
                            uw.a = null;
                            int deadChar = KeyCharacterMap.getDeadChar(num3.intValue(), unicodeChar);
                            numValueOf = Integer.valueOf(deadChar);
                            if (deadChar == 0) {
                                numValueOf = null;
                            }
                            if (numValueOf == null) {
                                numValueOf = Integer.valueOf(unicodeChar);
                            }
                        } else {
                            numValueOf = Integer.valueOf(unicodeChar);
                        }
                    }
                    if (numValueOf != null) {
                        xm = new XM(new StringBuilder().appendCodePoint(numValueOf.intValue()).toString(), 1);
                    } else {
                        xm = null;
                    }
                }
                RA2 ra2 = c2392Wz2.f;
                boolean z6 = c2392Wz2.d;
                if (xm != null) {
                    if (z6) {
                        c2392Wz2.a(Collections.singletonList(xm));
                        ra2.a = null;
                    } else {
                        i = 0;
                    }
                    z2 = i;
                } else if (Bg3.b(AbstractC7864tF0.h(keyEvent), 2) && (iB = c2392Wz2.j.B(keyEvent)) != 0) {
                    switch (iB) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case TYPE_UINT32_VALUE:
                        case TYPE_ENUM_VALUE:
                        case TYPE_SFIXED32_VALUE:
                        case 16:
                        case TYPE_SINT32_VALUE:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                            z = false;
                            break;
                        case TYPE_SINT64_VALUE:
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                        case 25:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                            z = true;
                            break;
                        default:
                            throw null;
                    }
                    if (!z || z6) {
                        C4696hQ1 c4696hQ1 = new C4696hQ1();
                        c4696hQ1.O = true;
                        C8269ul0 c8269ul0 = new C8269ul0(iB, c2392Wz2, c4696hQ1);
                        HA2 ha2D = c2392Wz2.a.d();
                        C6775pA2 c6775pA2 = c2392Wz2.c;
                        C2600Yz2 c2600Yz2 = new C2600Yz2(c6775pA2, c2392Wz2.g, ha2D, ra2);
                        c8269ul0.k(c2600Yz2);
                        if (!SA2.a(c2600Yz2.f, c6775pA2.b) || !AbstractC2894ag3.b(c2600Yz2.g, c6775pA2.a)) {
                            c2392Wz2.k.k(C6775pA2.a(c6775pA2, c2600Yz2.g, c2600Yz2.f, 4));
                        }
                        PG2 pg2 = c2392Wz2.h;
                        if (pg2 != null) {
                            pg2.f = true;
                        }
                        z2 = c4696hQ1.O;
                    }
                }
                return Boolean.valueOf(z2);
        }
    }
}
