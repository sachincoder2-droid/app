package defpackage;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class WF2 {
    public final Object fromJson(Reader reader) {
        return read(new HE0(reader));
    }

    public final Object fromJsonTree(BE0 be0) {
        try {
            KE0 ke0 = new KE0(KE0.h0);
            ke0.d0 = new Object[32];
            ke0.e0 = 0;
            ke0.f0 = new String[32];
            ke0.g0 = new int[32];
            ke0.A0(be0);
            return read(ke0);
        } catch (IOException e) {
            throw new CE0(e);
        }
    }

    public final WF2 nullSafe() {
        return new VF2(this);
    }

    public abstract Object read(HE0 he0);

    public final void toJson(Writer writer, Object obj) {
        write(new OE0(writer), obj);
    }

    public final BE0 toJsonTree(Object obj) {
        try {
            ME0 me0 = new ME0();
            write(me0, obj);
            ArrayList arrayList = me0.W;
            if (arrayList.isEmpty()) {
                return me0.Y;
            }
            throw new IllegalStateException("Expected one JSON element but was " + arrayList);
        } catch (IOException e) {
            throw new CE0(e);
        }
    }

    public abstract void write(OE0 oe0, Object obj);

    public final Object fromJson(String str) {
        return fromJson(new StringReader(str));
    }

    public final String toJson(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            toJson(stringWriter, obj);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
