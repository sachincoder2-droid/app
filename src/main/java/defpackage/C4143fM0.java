package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: fM0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4143fM0 implements InterfaceC7062qF1 {
    public final View O;
    public final RA0 P;
    public C3875eM0 S;
    public C4901iA2 T;
    public JL2 U;
    public Rect Z;
    public final C2805aM0 a0;
    public InterfaceC0139Bi0 Q = C7872tH0.j0;
    public InterfaceC0139Bi0 R = C7872tH0.k0;
    public C6775pA2 V = new C6775pA2(SA2.b, 4, "");
    public C8593vz0 W = C8593vz0.g;
    public final ArrayList X = new ArrayList();
    public final InterfaceC2793aJ0 Y = AbstractC3969eh3.a(new QA0(this, 7));

    public C4143fM0(View view, C9024xb c9024xb, RA0 ra0) {
        this.O = view;
        this.P = ra0;
        this.a0 = new C2805aM0(c9024xb, ra0);
    }

    @Override // defpackage.InterfaceC7062qF1
    public final InputConnection f(EditorInfo editorInfo) {
        int i;
        int i2;
        int i3 = 2;
        C6775pA2 c6775pA2 = this.V;
        String str = c6775pA2.a.O;
        C8593vz0 c8593vz0 = this.W;
        int i4 = c8593vz0.e;
        boolean zA = C8325uz0.a(i4, 1);
        boolean z = c8593vz0.a;
        if (zA) {
            i = z ? 6 : 0;
        } else if (C8325uz0.a(i4, 0)) {
            i = 1;
        } else if (C8325uz0.a(i4, 2)) {
            i = 2;
        } else if (C8325uz0.a(i4, 6)) {
            i = 5;
        } else if (C8325uz0.a(i4, 5)) {
            i = 7;
        } else if (C8325uz0.a(i4, 3)) {
            i = 3;
        } else if (C8325uz0.a(i4, 4)) {
            i = 4;
        } else {
            if (!C8325uz0.a(i4, 7)) {
                throw new IllegalStateException("invalid ImeAction".toString());
            }
        }
        editorInfo.imeOptions = i;
        CQ0.a.a(editorInfo, c8593vz0.f);
        int i5 = c8593vz0.d;
        if (AG0.a(i5, 1)) {
            i2 = 1;
        } else if (AG0.a(i5, 2)) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i2 = 1;
        } else if (AG0.a(i5, 3)) {
            i2 = 2;
        } else if (AG0.a(i5, 4)) {
            i2 = 3;
        } else if (AG0.a(i5, 5)) {
            i2 = 17;
        } else if (AG0.a(i5, 6)) {
            i2 = 33;
        } else if (AG0.a(i5, 7)) {
            i2 = 129;
        } else if (AG0.a(i5, 8)) {
            i2 = 18;
        } else {
            if (!AG0.a(i5, 9)) {
                throw new IllegalStateException("Invalid Keyboard Type".toString());
            }
            i2 = 8194;
        }
        editorInfo.inputType = i2;
        if (!z && (i2 & 1) == 1) {
            editorInfo.inputType = i2 | 131072;
            if (C8325uz0.a(c8593vz0.e, 1)) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if ((editorInfo.inputType & 1) == 1) {
            int i6 = c8593vz0.b;
            if (C9208yG0.a(i6, 1)) {
                editorInfo.inputType |= 4096;
            } else if (C9208yG0.a(i6, 2)) {
                editorInfo.inputType |= 8192;
            } else if (C9208yG0.a(i6, 3)) {
                editorInfo.inputType |= 16384;
            }
            if (c8593vz0.c) {
                editorInfo.inputType |= 32768;
            }
        }
        int i7 = SA2.c;
        long j = c6775pA2.b;
        editorInfo.initialSelStart = (int) (j >> 32);
        editorInfo.initialSelEnd = (int) (j & 4294967295L);
        X53.c(editorInfo, str);
        editorInfo.imeOptions |= 33554432;
        if (!AbstractC0161Bn2.a || AG0.a(i5, 7) || AG0.a(i5, 8)) {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
        } else {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
            F40.a.a(editorInfo);
        }
        C3073bM0 c3073bM0 = AbstractC3340cM0.a;
        if (C6748p50.c()) {
            C6748p50.a().i(editorInfo);
        }
        InputConnectionC2818aP1 inputConnectionC2818aP1 = new InputConnectionC2818aP1(this.V, new RF0(this, i3), this.W.c, this.S, this.T, this.U);
        this.X.add(new WeakReference(inputConnectionC2818aP1));
        return inputConnectionC2818aP1;
    }
}
