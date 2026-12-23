# csc418-final-132 - ShopCalc

CSC418 Final Lab, FA23-BSE-132 (N = 132).

| Parameter | Value |
|---|---|
| Application port | 8132 |
| Formula | score(x) = 8x + 2 |
| HighCPU threshold | 60% |
| Scrape interval | 10s |
| Image and container | shopcalc-132 |

- `Jenkinsfile`: build, test, package, image, approval, deploy, smoke test
- `.github/workflows/ci.yml`: tests, then amd64 and arm64 image build
- `ansible/`: node_exporter, Prometheus and alert rules

Monitoring setup: `cd ansible && ansible-playbook -i inventory.ini playbook.yml`
..
