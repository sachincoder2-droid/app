package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class EY implements X42 {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final InterfaceC0555Fi0 d;

    public EY(CharSequence charSequence, int i, int i2, InterfaceC0555Fi0 interfaceC0555Fi0) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = interfaceC0555Fi0;
    }

    @Override // defpackage.X42
    public final Iterator iterator() {
        return new DY(this);
    }
}
