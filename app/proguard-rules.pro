# Keep kotlinx.serialization data classes for Dua and Category JSON parsing
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
-keepclassmembers class kotlinx.serialization.json.** { *** Companion; }
-keepclasseswithmembers class kotlinx.serialization.json.** { kotlinx.serialization.KSerializer serializer(...); }
-keep,includedescriptorclasses class com.masnoonduas.app.data.**$$serializer { *; }
-keepclassmembers class com.masnoonduas.app.data.** { *** Companion; }
-keepclasseswithmembers class com.masnoonduas.app.data.** { kotlinx.serialization.KSerializer serializer(...); }
