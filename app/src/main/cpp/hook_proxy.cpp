#include <dlfcn.h>

namespace {

constexpr const char *kShadowHookPath = "/data/camera/libshadowhook.so";
constexpr const char *kCameraHookPath = "/data/camera/libCHMP4.so";

using MainHook = int (*)();

}  // namespace

// This function is resolved by name from the injected library.
// The original ELF exported the C++ symbol _Z11autoRunFuncv.
__attribute__((visibility("default"))) int autoRunFunc() {
  void *shadowHook = dlopen(kShadowHookPath, RTLD_NOW);
  if (shadowHook == nullptr || dlerror() != nullptr) {
    return -1;
  }

  void *cameraHook = dlopen(kCameraHookPath, RTLD_NOW);
  if (cameraHook == nullptr || dlerror() != nullptr) {
    return -1;
  }

  void *symbol = dlsym(cameraHook, "main_hook");
  if (symbol == nullptr || dlerror() != nullptr) {
    return -1;
  }

  reinterpret_cast<MainHook>(symbol)();
  return 0;
}
