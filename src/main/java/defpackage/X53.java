package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class X53 {
    public static final C2293Wb a = new C2293Wb(1000);
    public static final C2293Wb b;

    static {
        new C2293Wb(1007);
        new C2293Wb(1008);
        b = new C2293Wb(1002);
    }

    public static final InterfaceC6114mi1 a(PU pu) {
        InterfaceC6114mi1 interfaceC6114mi1 = (InterfaceC6114mi1) pu.N(C8289uq0.i0);
        if (interfaceC6114mi1 != null) {
            return interfaceC6114mi1;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.".toString());
    }

    public static C3440cj b(File file, InterfaceC0139Bi0 interfaceC0139Bi0) {
        String name;
        String str;
        C3440cj c3440cjK = Bb3.k(file, interfaceC0139Bi0);
        int iC = AbstractC0094Ax.C(c3440cjK.b);
        if (iC != 1) {
            if (iC == 3) {
                File file2 = AbstractC3806e6.a;
                name = file.getName();
                str = ": on-disk copy unreadable and no usable .bak; kept as .corrupt, starting empty";
            }
            return c3440cjK;
        }
        File file3 = AbstractC3806e6.a;
        name = file.getName();
        str = ": primary unreadable, restored from .bak";
        AbstractC0094Ax.v("[store] ", name, str);
        return c3440cjK;
    }

    public static void c(EditorInfo editorInfo, CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            G40.a(editorInfo, charSequence);
            return;
        }
        charSequence.getClass();
        if (i >= 30) {
            G40.a(editorInfo, charSequence);
            return;
        }
        int i2 = editorInfo.initialSelStart;
        int i3 = editorInfo.initialSelEnd;
        int i4 = i2 > i3 ? i3 : i2;
        if (i2 <= i3) {
            i2 = i3;
        }
        int length = charSequence.length();
        if (i4 < 0 || i2 > length) {
            d(editorInfo, null, 0, 0);
            return;
        }
        int i5 = editorInfo.inputType & 4095;
        if (i5 == 129 || i5 == 225 || i5 == 18) {
            d(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            d(editorInfo, charSequence, i4, i2);
            return;
        }
        int i6 = i2 - i4;
        int i7 = i6 > 1024 ? 0 : i6;
        int i8 = 2048 - i7;
        int iMin = Math.min(charSequence.length() - i2, i8 - Math.min(i4, (int) (((double) i8) * 0.8d)));
        int iMin2 = Math.min(i4, i8 - iMin);
        int i9 = i4 - iMin2;
        if (Character.isLowSurrogate(charSequence.charAt(i9))) {
            i9++;
            iMin2--;
        }
        if (Character.isHighSurrogate(charSequence.charAt((i2 + iMin) - 1))) {
            iMin--;
        }
        int i10 = iMin2 + i7;
        d(editorInfo, i7 != i6 ? TextUtils.concat(charSequence.subSequence(i9, i9 + iMin2), charSequence.subSequence(i2, iMin + i2)) : charSequence.subSequence(i9, i10 + iMin + i9), iMin2, i10);
    }

    public static void d(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i2);
    }

    public static boolean e(C3440cj c3440cj) {
        return c3440cj.b == 4;
    }

    public static final Object f(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        return a(interfaceC4174fU.h()).k0(new C2265Vu(9, interfaceC0139Bi0), interfaceC4174fU);
    }
}
