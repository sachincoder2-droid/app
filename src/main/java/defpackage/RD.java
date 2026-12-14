package defpackage;

import java.text.CharacterIterator;

/* JADX INFO: loaded from: classes.dex */
public final class RD implements CharacterIterator {
    public final CharSequence O;
    public final int Q;
    public final int P = 0;
    public int R = 0;

    public RD(int i, CharSequence charSequence) {
        this.O = charSequence;
        this.Q = i;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i = this.R;
        if (i == this.Q) {
            return (char) 65535;
        }
        return this.O.charAt(i);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.R = this.P;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return this.P;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.Q;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.R;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i = this.P;
        int i2 = this.Q;
        if (i == i2) {
            this.R = i2;
            return (char) 65535;
        }
        int i3 = i2 - 1;
        this.R = i3;
        return this.O.charAt(i3);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i = this.R + 1;
        this.R = i;
        int i2 = this.Q;
        if (i < i2) {
            return this.O.charAt(i);
        }
        this.R = i2;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i = this.R;
        if (i <= this.P) {
            return (char) 65535;
        }
        int i2 = i - 1;
        this.R = i2;
        return this.O.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i) {
        if (i > this.Q || this.P > i) {
            throw new IllegalArgumentException("invalid position");
        }
        this.R = i;
        return current();
    }
}
