package defpackage;

import java.text.BreakIterator;

/* JADX INFO: renamed from: Im0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0883Im0 extends Xa3 {
    public final BreakIterator O;

    public C0883Im0(CharSequence charSequence) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.O = characterInstance;
    }

    @Override // defpackage.Xa3
    public final int o(int i) {
        return this.O.following(i);
    }

    @Override // defpackage.Xa3
    public final int q(int i) {
        return this.O.preceding(i);
    }
}
