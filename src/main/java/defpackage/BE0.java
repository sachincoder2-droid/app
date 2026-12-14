package defpackage;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BE0 {
    public abstract BE0 d();

    public boolean e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public double f() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final C8664wE0 g() {
        if (this instanceof C8664wE0) {
            return (C8664wE0) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    public final EE0 h() {
        if (this instanceof EE0) {
            return (EE0) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    public final GE0 i() {
        if (this instanceof GE0) {
            return (GE0) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    public long j() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public Number k() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String l() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            OE0 oe0 = new OE0(stringWriter);
            oe0.S = true;
            XF2 xf2 = YF2.a;
            xf2.getClass();
            xf2.write(oe0, this);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
