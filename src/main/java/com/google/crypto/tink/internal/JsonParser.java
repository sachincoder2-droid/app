package com.google.crypto.tink.internal;

import defpackage.AbstractC1329Mu;
import defpackage.BE0;
import defpackage.C8664wE0;
import defpackage.DE0;
import defpackage.EE0;
import defpackage.GE0;
import defpackage.HE0;
import defpackage.IE0;
import defpackage.OE0;
import defpackage.WF2;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.StringReader;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class JsonParser {
    private static final JsonElementTypeAdapter JSON_ELEMENT = new JsonElementTypeAdapter(null);

    /* JADX INFO: renamed from: com.google.crypto.tink.internal.JsonParser$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$gson$stream$JsonToken;

        static {
            int[] iArr = new int[IE0.values().length];
            $SwitchMap$com$google$gson$stream$JsonToken = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[5] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[6] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[7] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[8] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static final class JsonElementTypeAdapter extends WF2 {
        private static final int RECURSION_LIMIT = 100;

        private JsonElementTypeAdapter() {
        }

        private BE0 readTerminal(HE0 he0, IE0 ie0) throws IOException {
            int iOrdinal = ie0.ordinal();
            if (iOrdinal == 5) {
                String strG0 = he0.g0();
                if (JsonParser.isValidString(strG0)) {
                    return new GE0(strG0);
                }
                throw new IOException("illegal characters in string");
            }
            if (iOrdinal == 6) {
                return new GE0(new LazilyParsedNumber(he0.g0()));
            }
            if (iOrdinal == 7) {
                return new GE0(Boolean.valueOf(he0.Q()));
            }
            if (iOrdinal == 8) {
                he0.c0();
                return DE0.O;
            }
            throw new IllegalStateException("Unexpected token: " + ie0);
        }

        @Nullable
        private BE0 tryBeginNesting(HE0 he0, IE0 ie0) {
            int iOrdinal = ie0.ordinal();
            if (iOrdinal == 0) {
                he0.c();
                return new C8664wE0();
            }
            if (iOrdinal != 2) {
                return null;
            }
            he0.d();
            return new EE0();
        }

        public /* synthetic */ JsonElementTypeAdapter(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // defpackage.WF2
        public BE0 read(HE0 he0) throws IOException {
            String strV;
            IE0 ie0S0 = he0.s0();
            BE0 be0TryBeginNesting = tryBeginNesting(he0, ie0S0);
            if (be0TryBeginNesting == null) {
                return readTerminal(he0, ie0S0);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (he0.H()) {
                    if (be0TryBeginNesting instanceof EE0) {
                        strV = he0.V();
                        if (!JsonParser.isValidString(strV)) {
                            throw new IOException("illegal characters in string");
                        }
                    } else {
                        strV = null;
                    }
                    IE0 ie0S1 = he0.s0();
                    BE0 be0TryBeginNesting2 = tryBeginNesting(he0, ie0S1);
                    boolean z = be0TryBeginNesting2 != null;
                    if (be0TryBeginNesting2 == null) {
                        be0TryBeginNesting2 = readTerminal(he0, ie0S1);
                    }
                    if (be0TryBeginNesting instanceof C8664wE0) {
                        ((C8664wE0) be0TryBeginNesting).m(be0TryBeginNesting2);
                    } else {
                        EE0 ee0 = (EE0) be0TryBeginNesting;
                        if (ee0.O.containsKey(strV)) {
                            throw new IOException(AbstractC1329Mu.h("duplicate key: ", strV));
                        }
                        ee0.m(strV, be0TryBeginNesting2);
                    }
                    if (z) {
                        arrayDeque.addLast(be0TryBeginNesting);
                        if (arrayDeque.size() > RECURSION_LIMIT) {
                            throw new IOException("too many recursions");
                        }
                        be0TryBeginNesting = be0TryBeginNesting2;
                    } else {
                        continue;
                    }
                } else {
                    if (be0TryBeginNesting instanceof C8664wE0) {
                        he0.w();
                    } else {
                        he0.y();
                    }
                    if (arrayDeque.isEmpty()) {
                        return be0TryBeginNesting;
                    }
                    be0TryBeginNesting = (BE0) arrayDeque.removeLast();
                }
            }
        }

        @Override // defpackage.WF2
        public void write(OE0 oe0, BE0 be0) {
            throw new UnsupportedOperationException("write is not supported");
        }
    }

    public static final class LazilyParsedNumber extends Number {
        private final String value;

        public LazilyParsedNumber(String str) {
            this.value = str;
        }

        private void readObject(ObjectInputStream objectInputStream) throws NotSerializableException {
            throw new NotSerializableException("serialization is not supported");
        }

        private Object writeReplace() throws NotSerializableException {
            throw new NotSerializableException("serialization is not supported");
        }

        @Override // java.lang.Number
        public double doubleValue() {
            return Double.parseDouble(this.value);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof LazilyParsedNumber) {
                return this.value.equals(((LazilyParsedNumber) obj).value);
            }
            return false;
        }

        @Override // java.lang.Number
        public float floatValue() {
            return Float.parseFloat(this.value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @Override // java.lang.Number
        public int intValue() {
            try {
                try {
                    return Integer.parseInt(this.value);
                } catch (NumberFormatException unused) {
                    return new BigDecimal(this.value).intValue();
                }
            } catch (NumberFormatException unused2) {
                return (int) Long.parseLong(this.value);
            }
        }

        @Override // java.lang.Number
        public long longValue() {
            try {
                return Long.parseLong(this.value);
            } catch (NumberFormatException unused) {
                return new BigDecimal(this.value).longValue();
            }
        }

        public String toString() {
            return this.value;
        }
    }

    private JsonParser() {
    }

    public static long getParsedNumberAsLongOrThrow(BE0 be0) {
        if (be0.k() instanceof LazilyParsedNumber) {
            return Long.parseLong(be0.k().toString());
        }
        throw new IllegalArgumentException("does not contain a parsed number.");
    }

    public static boolean isValidString(String str) {
        int length = str.length();
        int i = 0;
        while (i != length) {
            char cCharAt = str.charAt(i);
            int i2 = i + 1;
            if (!Character.isSurrogate(cCharAt)) {
                i = i2;
            } else {
                if (Character.isLowSurrogate(cCharAt) || i2 == length || !Character.isLowSurrogate(str.charAt(i2))) {
                    return false;
                }
                i += 2;
            }
        }
        return true;
    }

    public static BE0 parse(String str) throws IOException {
        try {
            HE0 he0 = new HE0(new StringReader(str));
            he0.P = false;
            return JSON_ELEMENT.read(he0);
        } catch (NumberFormatException e) {
            throw new IOException(e);
        }
    }
}
