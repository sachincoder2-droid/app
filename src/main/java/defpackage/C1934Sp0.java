package defpackage;

import android.graphics.PointF;
import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: Sp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1934Sp0 {
    public static final C1934Sp0 a = new C1934Sp0();

    private final void C(C3875eM0 c3875eM0, SelectGesture selectGesture, C4901iA2 c4901iA2) {
        if (c4901iA2 != null) {
            long jH = AbstractC3944ec3.h(c3875eM0, Lf3.j(selectGesture.getSelectionArea()), G(selectGesture.getGranularity()));
            C3875eM0 c3875eM1 = c4901iA2.d;
            if (c3875eM1 != null) {
                c3875eM1.g(jH);
            }
            C3875eM0 c3875eM2 = c4901iA2.d;
            if (c3875eM2 != null) {
                c3875eM2.f(SA2.b);
            }
            if (SA2.b(jH)) {
                return;
            }
            c4901iA2.u(false);
            c4901iA2.r(EnumC6410np0.O);
        }
    }

    private final void D(EE2 ee2, SelectGesture selectGesture, IA2 ia2) {
        Lf3.j(selectGesture.getSelectionArea());
        G(selectGesture.getGranularity());
        throw null;
    }

    private final void E(C3875eM0 c3875eM0, SelectRangeGesture selectRangeGesture, C4901iA2 c4901iA2) {
        if (c4901iA2 != null) {
            long jA = AbstractC3944ec3.a(c3875eM0, Lf3.j(selectRangeGesture.getSelectionStartArea()), Lf3.j(selectRangeGesture.getSelectionEndArea()), G(selectRangeGesture.getGranularity()));
            C3875eM0 c3875eM1 = c4901iA2.d;
            if (c3875eM1 != null) {
                c3875eM1.g(jA);
            }
            C3875eM0 c3875eM2 = c4901iA2.d;
            if (c3875eM2 != null) {
                c3875eM2.f(SA2.b);
            }
            if (SA2.b(jA)) {
                return;
            }
            c4901iA2.u(false);
            c4901iA2.r(EnumC6410np0.O);
        }
    }

    private final void F(EE2 ee2, SelectRangeGesture selectRangeGesture, IA2 ia2) {
        Lf3.j(selectRangeGesture.getSelectionStartArea());
        Lf3.j(selectRangeGesture.getSelectionEndArea());
        G(selectRangeGesture.getGranularity());
        throw null;
    }

    private final int G(int i) {
        return i != 1 ? 0 : 1;
    }

    private final int a(EE2 ee2, HandwritingGesture handwritingGesture) {
        throw null;
    }

    private final int b(HandwritingGesture handwritingGesture, InterfaceC0139Bi0 interfaceC0139Bi0) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        interfaceC0139Bi0.k(new XM(fallbackText, 1));
        return 5;
    }

    private final int c(C3875eM0 c3875eM0, DeleteGesture deleteGesture, C0950Jd c0950Jd, InterfaceC0139Bi0 interfaceC0139Bi0) {
        int iG = G(deleteGesture.getGranularity());
        long jH = AbstractC3944ec3.h(c3875eM0, Lf3.j(deleteGesture.getDeletionArea()), iG);
        if (SA2.b(jH)) {
            return a.b(AbstractC1726Qp0.j(deleteGesture), interfaceC0139Bi0);
        }
        h(jH, c0950Jd, iG == 1, interfaceC0139Bi0);
        return 1;
    }

    private final int d(EE2 ee2, DeleteGesture deleteGesture, IA2 ia2) {
        G(deleteGesture.getGranularity());
        Lf3.j(deleteGesture.getDeletionArea());
        throw null;
    }

    private final int e(C3875eM0 c3875eM0, DeleteRangeGesture deleteRangeGesture, C0950Jd c0950Jd, InterfaceC0139Bi0 interfaceC0139Bi0) {
        int iG = G(deleteRangeGesture.getGranularity());
        long jA = AbstractC3944ec3.a(c3875eM0, Lf3.j(deleteRangeGesture.getDeletionStartArea()), Lf3.j(deleteRangeGesture.getDeletionEndArea()), iG);
        if (SA2.b(jA)) {
            return a.b(AbstractC1726Qp0.j(deleteRangeGesture), interfaceC0139Bi0);
        }
        h(jA, c0950Jd, iG == 1, interfaceC0139Bi0);
        return 1;
    }

    private final int f(EE2 ee2, DeleteRangeGesture deleteRangeGesture, IA2 ia2) {
        G(deleteRangeGesture.getGranularity());
        Lf3.j(deleteRangeGesture.getDeletionStartArea());
        Lf3.j(deleteRangeGesture.getDeletionEndArea());
        throw null;
    }

    private final void g(EE2 ee2, long j, boolean z) {
        if (!z) {
            throw null;
        }
        throw null;
    }

    private final void h(long j, C0950Jd c0950Jd, boolean z, InterfaceC0139Bi0 interfaceC0139Bi0) {
        if (z) {
            int i = SA2.c;
            int iCharCount = (int) (j >> 32);
            int iCharCount2 = (int) (j & 4294967295L);
            int iCodePointBefore = iCharCount > 0 ? Character.codePointBefore(c0950Jd, iCharCount) : 10;
            int iCodePointAt = iCharCount2 < c0950Jd.length() ? Character.codePointAt(c0950Jd, iCharCount2) : 10;
            if (AbstractC3944ec3.l(iCodePointBefore) && (AbstractC3944ec3.k(iCodePointAt) || AbstractC3944ec3.j(iCodePointAt))) {
                do {
                    iCharCount -= Character.charCount(iCodePointBefore);
                    if (iCharCount == 0) {
                        break;
                    } else {
                        iCodePointBefore = Character.codePointBefore(c0950Jd, iCharCount);
                    }
                } while (AbstractC3944ec3.l(iCodePointBefore));
                j = Pa3.b(iCharCount, iCharCount2);
            } else if (AbstractC3944ec3.l(iCodePointAt) && (AbstractC3944ec3.k(iCodePointBefore) || AbstractC3944ec3.j(iCodePointBefore))) {
                do {
                    iCharCount2 += Character.charCount(iCodePointAt);
                    if (iCharCount2 == c0950Jd.length()) {
                        break;
                    } else {
                        iCodePointAt = Character.codePointAt(c0950Jd, iCharCount2);
                    }
                } while (AbstractC3944ec3.l(iCodePointAt));
                j = Pa3.b(iCharCount, iCharCount2);
            }
        }
        int i2 = (int) (4294967295L & j);
        interfaceC0139Bi0.k(new C2038Tp0(new InterfaceC9154y40[]{new A52(i2, i2), new C9011xY(SA2.c(j), 0)}));
    }

    private final int k(C3875eM0 c3875eM0, InsertGesture insertGesture, JL2 jl2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        HA2 ha2D;
        GA2 ga2;
        GA2 ga3;
        C7994tj1 c7994tj1;
        InterfaceC7876tI0 interfaceC7876tI0C;
        long jV;
        int iG;
        if (jl2 == null) {
            return b(AbstractC1726Qp0.j(insertGesture), interfaceC0139Bi0);
        }
        PointF insertionPoint = insertGesture.getInsertionPoint();
        long jA = R73.a(insertionPoint.x, insertionPoint.y);
        HA2 ha2D2 = c3875eM0.d();
        int iE = (ha2D2 == null || (ga3 = ha2D2.a) == null || (c7994tj1 = ga3.b) == null || (interfaceC7876tI0C = c3875eM0.c()) == null || (iG = AbstractC3944ec3.g(c7994tj1, (jV = interfaceC7876tI0C.v(jA)), jl2)) == -1) ? -1 : c7994tj1.e(C1935Sp1.a(jV, (c7994tj1.b(iG) + c7994tj1.d(iG)) / 2.0f, 1));
        if (iE == -1 || !((ha2D = c3875eM0.d()) == null || (ga2 = ha2D.a) == null || !AbstractC3944ec3.c(ga2, iE))) {
            return b(AbstractC1726Qp0.j(insertGesture), interfaceC0139Bi0);
        }
        m(iE, insertGesture.getTextToInsert(), interfaceC0139Bi0);
        return 1;
    }

    private final int l(EE2 ee2, InsertGesture insertGesture, IA2 ia2, JL2 jl2) {
        PointF insertionPoint = insertGesture.getInsertionPoint();
        R73.a(insertionPoint.x, insertionPoint.y);
        throw null;
    }

    private final void m(int i, String str, InterfaceC0139Bi0 interfaceC0139Bi0) {
        interfaceC0139Bi0.k(new C2038Tp0(new InterfaceC9154y40[]{new A52(i, i), new XM(str, 1)}));
    }

    private final int n(C3875eM0 c3875eM0, JoinOrSplitGesture joinOrSplitGesture, C0950Jd c0950Jd, JL2 jl2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        HA2 ha2D;
        GA2 ga2;
        GA2 ga3;
        C7994tj1 c7994tj1;
        InterfaceC7876tI0 interfaceC7876tI0C;
        long jV;
        int iG;
        if (jl2 == null) {
            return b(AbstractC1726Qp0.j(joinOrSplitGesture), interfaceC0139Bi0);
        }
        PointF joinOrSplitPoint = joinOrSplitGesture.getJoinOrSplitPoint();
        long jA = R73.a(joinOrSplitPoint.x, joinOrSplitPoint.y);
        HA2 ha2D2 = c3875eM0.d();
        int iE = (ha2D2 == null || (ga3 = ha2D2.a) == null || (c7994tj1 = ga3.b) == null || (interfaceC7876tI0C = c3875eM0.c()) == null || (iG = AbstractC3944ec3.g(c7994tj1, (jV = interfaceC7876tI0C.v(jA)), jl2)) == -1) ? -1 : c7994tj1.e(C1935Sp1.a(jV, (c7994tj1.b(iG) + c7994tj1.d(iG)) / 2.0f, 1));
        if (iE == -1 || !((ha2D = c3875eM0.d()) == null || (ga2 = ha2D.a) == null || !AbstractC3944ec3.c(ga2, iE))) {
            return b(AbstractC1726Qp0.j(joinOrSplitGesture), interfaceC0139Bi0);
        }
        int iCharCount = iE;
        while (iCharCount > 0) {
            int iCodePointBefore = Character.codePointBefore(c0950Jd, iCharCount);
            if (!AbstractC3944ec3.k(iCodePointBefore)) {
                break;
            }
            iCharCount -= Character.charCount(iCodePointBefore);
        }
        while (iE < c0950Jd.length()) {
            int iCodePointAt = Character.codePointAt(c0950Jd, iE);
            if (!AbstractC3944ec3.k(iCodePointAt)) {
                break;
            }
            iE += Character.charCount(iCodePointAt);
        }
        long jB = Pa3.b(iCharCount, iE);
        if (SA2.b(jB)) {
            m((int) (jB >> 32), " ", interfaceC0139Bi0);
        } else {
            h(jB, c0950Jd, false, interfaceC0139Bi0);
        }
        return 1;
    }

    private final int o(EE2 ee2, JoinOrSplitGesture joinOrSplitGesture, IA2 ia2, JL2 jl2) {
        throw null;
    }

    private final int p(C3875eM0 c3875eM0, RemoveSpaceGesture removeSpaceGesture, C0950Jd c0950Jd, JL2 jl2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        long jF;
        int i;
        int i2;
        int i3;
        String string;
        HA2 ha2D = c3875eM0.d();
        GA2 ga2 = ha2D != null ? ha2D.a : null;
        PointF startPoint = removeSpaceGesture.getStartPoint();
        long jA = R73.a(startPoint.x, startPoint.y);
        PointF endPoint = removeSpaceGesture.getEndPoint();
        long jA2 = R73.a(endPoint.x, endPoint.y);
        InterfaceC7876tI0 interfaceC7876tI0C = c3875eM0.c();
        if (ga2 == null || interfaceC7876tI0C == null) {
            jF = SA2.b;
        } else {
            long jV = interfaceC7876tI0C.v(jA);
            long jV2 = interfaceC7876tI0C.v(jA2);
            C7994tj1 c7994tj1 = ga2.b;
            int iG = AbstractC3944ec3.g(c7994tj1, jV, jl2);
            int iG2 = AbstractC3944ec3.g(c7994tj1, jV2, jl2);
            if (iG != -1) {
                if (iG2 != -1) {
                    iG = Math.min(iG, iG2);
                }
                iG2 = iG;
            } else if (iG2 == -1) {
                jF = SA2.b;
            }
            float fB = (c7994tj1.b(iG2) + c7994tj1.d(iG2)) / 2;
            jF = c7994tj1.f(new C6298nP1(Math.min(C1935Sp1.e(jV), C1935Sp1.e(jV2)), fB - 0.1f, Math.max(C1935Sp1.e(jV), C1935Sp1.e(jV2)), fB + 0.1f), 0, C7191qj1.f0);
        }
        if (SA2.b(jF)) {
            return a.b(AbstractC1726Qp0.j(removeSpaceGesture), interfaceC0139Bi0);
        }
        String string2 = c0950Jd.subSequence(SA2.e(jF), SA2.d(jF)).toString();
        C6869pY0 c6869pY0A = AbstractC3697dg3.a(Pattern.compile("\\s+").matcher(string2), 0, string2);
        if (c6869pY0A == null) {
            string = string2.toString();
            i2 = -1;
            i = -1;
        } else {
            int length = string2.length();
            StringBuilder sb = new StringBuilder(length);
            int i4 = 0;
            i = -1;
            while (true) {
                sb.append((CharSequence) string2, i4, c6869pY0A.b().O);
                if (i == -1) {
                    i = c6869pY0A.b().O;
                }
                i2 = c6869pY0A.b().P + 1;
                sb.append((CharSequence) "");
                i3 = c6869pY0A.b().P + 1;
                c6869pY0A = c6869pY0A.c();
                if (i3 >= length || c6869pY0A == null) {
                    break;
                }
                i4 = i3;
            }
            if (i3 < length) {
                sb.append((CharSequence) string2, i3, length);
            }
            string = sb.toString();
        }
        if (i == -1 || i2 == -1) {
            return b(AbstractC1726Qp0.j(removeSpaceGesture), interfaceC0139Bi0);
        }
        int i5 = (int) (jF >> 32);
        interfaceC0139Bi0.k(new C2038Tp0(new InterfaceC9154y40[]{new A52(i5 + i, i5 + i2), new XM(string.substring(i, string.length() - (SA2.c(jF) - i2)), 1)}));
        return 1;
    }

    private final int q(EE2 ee2, RemoveSpaceGesture removeSpaceGesture, IA2 ia2, JL2 jl2) {
        throw null;
    }

    private final int r(C3875eM0 c3875eM0, SelectGesture selectGesture, C4901iA2 c4901iA2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        long jH = AbstractC3944ec3.h(c3875eM0, Lf3.j(selectGesture.getSelectionArea()), G(selectGesture.getGranularity()));
        if (SA2.b(jH)) {
            return a.b(AbstractC1726Qp0.j(selectGesture), interfaceC0139Bi0);
        }
        v(jH, c4901iA2, interfaceC0139Bi0);
        return 1;
    }

    private final int s(EE2 ee2, SelectGesture selectGesture, IA2 ia2) {
        Lf3.j(selectGesture.getSelectionArea());
        G(selectGesture.getGranularity());
        throw null;
    }

    private final int t(C3875eM0 c3875eM0, SelectRangeGesture selectRangeGesture, C4901iA2 c4901iA2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        long jA = AbstractC3944ec3.a(c3875eM0, Lf3.j(selectRangeGesture.getSelectionStartArea()), Lf3.j(selectRangeGesture.getSelectionEndArea()), G(selectRangeGesture.getGranularity()));
        if (SA2.b(jA)) {
            return a.b(AbstractC1726Qp0.j(selectRangeGesture), interfaceC0139Bi0);
        }
        v(jA, c4901iA2, interfaceC0139Bi0);
        return 1;
    }

    private final int u(EE2 ee2, SelectRangeGesture selectRangeGesture, IA2 ia2) {
        Lf3.j(selectRangeGesture.getSelectionStartArea());
        Lf3.j(selectRangeGesture.getSelectionEndArea());
        G(selectRangeGesture.getGranularity());
        throw null;
    }

    private final void v(long j, C4901iA2 c4901iA2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        int i = SA2.c;
        interfaceC0139Bi0.k(new A52((int) (j >> 32), (int) (j & 4294967295L)));
        if (c4901iA2 != null) {
            c4901iA2.h(true);
        }
    }

    private final void w(C3875eM0 c3875eM0, DeleteGesture deleteGesture, C4901iA2 c4901iA2) {
        if (c4901iA2 != null) {
            long jH = AbstractC3944ec3.h(c3875eM0, Lf3.j(deleteGesture.getDeletionArea()), G(deleteGesture.getGranularity()));
            C3875eM0 c3875eM1 = c4901iA2.d;
            if (c3875eM1 != null) {
                c3875eM1.f(jH);
            }
            C3875eM0 c3875eM2 = c4901iA2.d;
            if (c3875eM2 != null) {
                c3875eM2.g(SA2.b);
            }
            if (SA2.b(jH)) {
                return;
            }
            c4901iA2.u(false);
            c4901iA2.r(EnumC6410np0.O);
        }
    }

    private final void x(EE2 ee2, DeleteGesture deleteGesture, IA2 ia2) {
        Lf3.j(deleteGesture.getDeletionArea());
        G(deleteGesture.getGranularity());
        throw null;
    }

    private final void y(C3875eM0 c3875eM0, DeleteRangeGesture deleteRangeGesture, C4901iA2 c4901iA2) {
        if (c4901iA2 != null) {
            long jA = AbstractC3944ec3.a(c3875eM0, Lf3.j(deleteRangeGesture.getDeletionStartArea()), Lf3.j(deleteRangeGesture.getDeletionEndArea()), G(deleteRangeGesture.getGranularity()));
            C3875eM0 c3875eM1 = c4901iA2.d;
            if (c3875eM1 != null) {
                c3875eM1.f(jA);
            }
            C3875eM0 c3875eM2 = c4901iA2.d;
            if (c3875eM2 != null) {
                c3875eM2.g(SA2.b);
            }
            if (SA2.b(jA)) {
                return;
            }
            c4901iA2.u(false);
            c4901iA2.r(EnumC6410np0.O);
        }
    }

    private final void z(EE2 ee2, DeleteRangeGesture deleteRangeGesture, IA2 ia2) {
        Lf3.j(deleteRangeGesture.getDeletionStartArea());
        Lf3.j(deleteRangeGesture.getDeletionEndArea());
        G(deleteRangeGesture.getGranularity());
        throw null;
    }

    public final boolean A(C3875eM0 c3875eM0, PreviewableHandwritingGesture previewableHandwritingGesture, C4901iA2 c4901iA2, CancellationSignal cancellationSignal) {
        GA2 ga2;
        FA2 fa2;
        C0950Jd c0950Jd = c3875eM0.j;
        if (c0950Jd == null) {
            return false;
        }
        HA2 ha2D = c3875eM0.d();
        if (!c0950Jd.equals((ha2D == null || (ga2 = ha2D.a) == null || (fa2 = ga2.a) == null) ? null : fa2.a)) {
            return false;
        }
        if (AbstractC1726Qp0.u(previewableHandwritingGesture)) {
            C(c3875eM0, AbstractC1726Qp0.m(previewableHandwritingGesture), c4901iA2);
        } else if (AbstractC7684sb.q(previewableHandwritingGesture)) {
            w(c3875eM0, AbstractC7684sb.g(previewableHandwritingGesture), c4901iA2);
        } else if (AbstractC7684sb.v(previewableHandwritingGesture)) {
            E(c3875eM0, AbstractC7684sb.j(previewableHandwritingGesture), c4901iA2);
        } else {
            if (!AbstractC7684sb.x(previewableHandwritingGesture)) {
                return false;
            }
            y(c3875eM0, AbstractC7684sb.h(previewableHandwritingGesture), c4901iA2);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new C4694hQ(c4901iA2, 1));
        return true;
    }

    public final boolean B(EE2 ee2, PreviewableHandwritingGesture previewableHandwritingGesture, IA2 ia2, CancellationSignal cancellationSignal) {
        if (AbstractC1726Qp0.u(previewableHandwritingGesture)) {
            D(ee2, AbstractC1726Qp0.m(previewableHandwritingGesture), ia2);
        } else if (AbstractC7684sb.q(previewableHandwritingGesture)) {
            x(ee2, AbstractC7684sb.g(previewableHandwritingGesture), ia2);
        } else if (AbstractC7684sb.v(previewableHandwritingGesture)) {
            F(ee2, AbstractC7684sb.j(previewableHandwritingGesture), ia2);
        } else {
            if (!AbstractC7684sb.x(previewableHandwritingGesture)) {
                return false;
            }
            z(ee2, AbstractC7684sb.h(previewableHandwritingGesture), ia2);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new C1830Rp0());
        return true;
    }

    public final int i(C3875eM0 c3875eM0, HandwritingGesture handwritingGesture, C4901iA2 c4901iA2, JL2 jl2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        GA2 ga2;
        FA2 fa2;
        C0950Jd c0950Jd = c3875eM0.j;
        if (c0950Jd == null) {
            return 3;
        }
        HA2 ha2D = c3875eM0.d();
        if (!c0950Jd.equals((ha2D == null || (ga2 = ha2D.a) == null || (fa2 = ga2.a) == null) ? null : fa2.a)) {
            return 3;
        }
        if (AbstractC1726Qp0.u(handwritingGesture)) {
            return r(c3875eM0, AbstractC1726Qp0.m(handwritingGesture), c4901iA2, interfaceC0139Bi0);
        }
        if (AbstractC7684sb.q(handwritingGesture)) {
            return c(c3875eM0, AbstractC7684sb.g(handwritingGesture), c0950Jd, interfaceC0139Bi0);
        }
        if (AbstractC7684sb.v(handwritingGesture)) {
            return t(c3875eM0, AbstractC7684sb.j(handwritingGesture), c4901iA2, interfaceC0139Bi0);
        }
        if (AbstractC7684sb.x(handwritingGesture)) {
            return e(c3875eM0, AbstractC7684sb.h(handwritingGesture), c0950Jd, interfaceC0139Bi0);
        }
        if (AbstractC1726Qp0.r(handwritingGesture)) {
            return n(c3875eM0, AbstractC1726Qp0.k(handwritingGesture), c0950Jd, jl2, interfaceC0139Bi0);
        }
        if (AbstractC7684sb.z(handwritingGesture)) {
            return k(c3875eM0, AbstractC7684sb.i(handwritingGesture), jl2, interfaceC0139Bi0);
        }
        if (AbstractC7684sb.B(handwritingGesture)) {
            return p(c3875eM0, AbstractC1726Qp0.l(handwritingGesture), c0950Jd, jl2, interfaceC0139Bi0);
        }
        return 2;
    }

    public final int j(EE2 ee2, HandwritingGesture handwritingGesture, IA2 ia2, JL2 jl2) {
        if (AbstractC1726Qp0.u(handwritingGesture)) {
            return s(ee2, AbstractC1726Qp0.m(handwritingGesture), ia2);
        }
        if (AbstractC7684sb.q(handwritingGesture)) {
            return d(ee2, AbstractC7684sb.g(handwritingGesture), ia2);
        }
        if (AbstractC7684sb.v(handwritingGesture)) {
            return u(ee2, AbstractC7684sb.j(handwritingGesture), ia2);
        }
        if (AbstractC7684sb.x(handwritingGesture)) {
            return f(ee2, AbstractC7684sb.h(handwritingGesture), ia2);
        }
        if (AbstractC1726Qp0.r(handwritingGesture)) {
            return o(ee2, AbstractC1726Qp0.k(handwritingGesture), ia2, jl2);
        }
        if (AbstractC7684sb.z(handwritingGesture)) {
            return l(ee2, AbstractC7684sb.i(handwritingGesture), ia2, jl2);
        }
        if (AbstractC7684sb.B(handwritingGesture)) {
            return q(ee2, AbstractC1726Qp0.l(handwritingGesture), ia2, jl2);
        }
        return 2;
    }
}
