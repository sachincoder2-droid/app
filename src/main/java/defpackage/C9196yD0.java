package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: yD0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C9196yD0 extends IOException {
    public boolean O;

    public static C9196yD0 a() {
        return new C9196yD0("Protocol message had invalid UTF-8.");
    }

    public static C8928xD0 b() {
        return new C8928xD0("Protocol message tag had invalid wire type.");
    }

    public static C9196yD0 c() {
        return new C9196yD0("CodedInputStream encountered a malformed varint.");
    }

    public static C9196yD0 d() {
        return new C9196yD0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static C9196yD0 e() {
        return new C9196yD0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
