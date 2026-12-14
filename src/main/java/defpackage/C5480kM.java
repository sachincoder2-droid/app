package defpackage;

import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: kM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5480kM extends IOException {
    public /* synthetic */ C5480kM(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }

    public C5480kM(String str, IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str), indexOutOfBoundsException);
    }

    public C5480kM(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        if (str != null) {
            sb.append(": ".concat(str));
        }
        super(sb.toString());
    }
}
