package defpackage;

import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: a90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2752a90 {
    public static final Set a = B52.i("red", "laal", "lal", "crimson", "scarlet");

    public static JSONArray a() {
        return new JSONArray().put(AbstractC0094Ax.p("role", "user").put("content", new JSONArray().put(new JSONObject().put("type", "text").put("text", "What colour fills this picture? Answer with the one word.")).put(AbstractC0094Ax.p("type", "image_url").put("image_url", new JSONObject().put("url", "data:image/jpeg;base64,/9j/4AAQSkZJRgABAQAAAQABAAD/2wBDAAUDBAQEAwUEBAQFBQUGBwwIBwcHBw8LCwkMEQ8SEhEPERETFhwXExQaFRERGCEYGh0dHx8fExciJCIeJBweHx7/2wBDAQUFBQcGBw4ICA4eFBEUHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh7/wAARCABgAGADASIAAhEBAxEB/8QAHwAAAQUBAQEBAQEAAAAAAAAAAAECAwQFBgcICQoL/8QAtRAAAgEDAwIEAwUFBAQAAAF9AQIDAAQRBRIhMUEGE1FhByJxFDKBkaEII0KxwRVS0fAkM2JyggkKFhcYGRolJicoKSo0NTY3ODk6Q0RFRkdISUpTVFVWV1hZWmNkZWZnaGlqc3R1dnd4eXqDhIWGh4iJipKTlJWWl5iZmqKjpKWmp6ipqrKztLW2t7i5usLDxMXGx8jJytLT1NXW19jZ2uHi4+Tl5ufo6erx8vP09fb3+Pn6/8QAHwEAAwEBAQEBAQEBAQAAAAAAAAECAwQFBgcICQoL/8QAtREAAgECBAQDBAcFBAQAAQJ3AAECAxEEBSExBhJBUQdhcRMiMoEIFEKRobHBCSMzUvAVYnLRChYkNOEl8RcYGRomJygpKjU2Nzg5OkNERUZHSElKU1RVVldYWVpjZGVmZ2hpanN0dXZ3eHl6goOEhYaHiImKkpOUlZaXmJmaoqOkpaanqKmqsrO0tba3uLm6wsPExcbHyMnK0tPU1dbX2Nna4uPk5ebn6Onq8vP09fb3+Pn6/9oADAMBAAIRAxEAPwDzKiiiviT+oAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKAP//Z")))));
    }

    public static T7 b(String str, DR0 dr0) {
        T7 t7;
        if (dr0 instanceof BR0) {
            String str2 = ((BR0) dr0).a;
            if (!AbstractC5868ln2.x(str2, "लाल", false)) {
                StringBuilder sb = new StringBuilder();
                int length = str2.length();
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        char lowerCase = i < str2.length() ? Character.toLowerCase(str2.charAt(i)) : ' ';
                        if ('a' <= lowerCase && lowerCase < '{') {
                            sb.append(lowerCase);
                        } else if (!a.contains(sb.toString())) {
                            sb.setLength(0);
                        }
                        if (i == length) {
                            break;
                        }
                        i++;
                    }
                }
                t7 = new T7(false, AbstractC7055qD2.k(str, " answered but did not name the colour of the test picture, so it probably cannot see images. It said: \"", AbstractC5868ln2.p0(120, str2), "\""));
            }
            return new T7(true, str.concat(" can see: it named the colour of the test picture."));
        }
        if (dr0 instanceof AR0) {
            t7 = new T7(false, AbstractC7055qD2.k(str, " did not take the picture (", AbstractC5868ln2.p0(160, ((AR0) dr0).a), ")."));
        } else {
            if (!(dr0 instanceof C9520zR0)) {
                throw new C6288nN();
            }
            t7 = new T7(false, AbstractC6079mb1.f("Could not check ", str, " right now (", AbstractC5868ln2.p0(160, ((C9520zR0) dr0).a), ")."));
        }
        return t7;
    }
}
