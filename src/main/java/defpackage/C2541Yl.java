package defpackage;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;

/* JADX INFO: renamed from: Yl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2541Yl {
    public final long a;

    public C2541Yl(long j) {
        this.a = j;
    }

    public static C2541Yl a(BufferedReader bufferedReader) throws IOException {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        C2541Yl c2541Yl = new C2541Yl(Long.parseLong(jsonReader.nextString()));
                        jsonReader.close();
                        return c2541Yl;
                    }
                    C2541Yl c2541Yl2 = new C2541Yl(jsonReader.nextLong());
                    jsonReader.close();
                    return c2541Yl2;
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } catch (Throwable th) {
            jsonReader.close();
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2541Yl) {
            return this.a == ((C2541Yl) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return ((int) ((j >>> 32) ^ j)) ^ 1000003;
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, "}", new StringBuilder("LogResponse{nextRequestWaitMillis="));
    }
}
