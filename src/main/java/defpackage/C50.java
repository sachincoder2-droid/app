package defpackage;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class C50 implements A50 {
    public final String O;

    @Override // defpackage.A50
    public Object a() {
        return this;
    }

    @Override // defpackage.A50
    public boolean b(CharSequence charSequence, int i, int i2, C4389gG2 c4389gG2) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.O)) {
            return true;
        }
        c4389gG2.c = (c4389gG2.c & 3) | 4;
        return false;
    }
}
