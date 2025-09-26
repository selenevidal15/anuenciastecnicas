declare var processo: Process;

interface Process {
  env: Env
}

interface Env {
  USERNAME: string
}

interface globalEnvironment {
  process: Process
}
